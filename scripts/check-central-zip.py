#!/usr/bin/env python3
"""Compare the files of a Maven Central zip with the committed list in scripts/central-files.txt.

The zip must hold each file of the list, each with its .asc, .md5 and .sha1 file, and nothing else.
Extra checksum files (.sha256, .sha512) are allowed.
Each Kotlin Archive (.kar.xz) must hold a klib for each web and native platform in the module.yaml of its module, and
no other klib.
Only the kiterender-surface-natives artifacts may hold a native library, and no other POM may name them.

Usage: python3 scripts/check-central-zip.py <zip> <version>
"""
from pathlib import Path
import io
import lzma
import re
import sys
import zipfile

ROOT = Path(__file__).resolve().parents[1]
SIDE_FILES = (".asc", ".md5", ".sha1")
EXTRA_CHECKSUMS = (".sha256", ".sha512")
# The platforms that a KAR does not hold. Each one has an artifact of its own.
SEPARATE = {"jvm", "android"}
NATIVE_FILES = (".so", ".dylib", ".dll", ".jnilib")
NATIVES = "kiterender-surface-natives-"


def native_problems(bundle, names):
    """Native files outside the natives artifacts, and POMs that pull a natives artifact in."""
    problems = []
    for name in sorted(names):
        if NATIVES in name:
            continue
        if name.endswith((".jar", ".aar")):
            with zipfile.ZipFile(io.BytesIO(bundle.read(name))) as archive:
                problems += [f"a native file in {name}: {m}" for m in archive.namelist() if m.endswith(NATIVE_FILES)]
        elif name.endswith((".pom", ".module")) and NATIVES in bundle.read(name).decode("utf-8", "replace"):
            problems.append(f"{name} names a natives artifact, so a user of it gets native code")
    return problems


def kar_problems(bundle, names):
    """Differences between the klibs in each KAR, a zip file inside an XZ stream, and the platforms of its module."""
    problems = []
    for name in sorted(n for n in names if n.endswith(".kar.xz")):
        module = name.split("/")[-3]
        text = (ROOT / module / "module.yaml").read_text()
        block = re.search(r"(?m)^  platforms:\n((?:    - .*\n)+)", text)
        if not block:
            problems.append(f"{module}/module.yaml has no platform list")
            continue
        expected = set(re.findall(r"- (\w+)", block.group(1))) - SEPARATE
        with zipfile.ZipFile(io.BytesIO(lzma.decompress(bundle.read(name)))) as kar:
            found = {n.split("/")[1] for n in kar.namelist() if re.fullmatch(r"platform/\w+/default/manifest", n)}
        problems += [f"{module}: the KAR has no klib for {p}" for p in sorted(expected - found)]
        problems += [f"{module}: the KAR has a klib for {p}, which module.yaml does not name" for p in sorted(found - expected)]
    return problems


def main():
    if len(sys.argv) != 3:
        print(__doc__.strip().splitlines()[-1], file=sys.stderr)
        sys.exit(2)
    zip_path, version = Path(sys.argv[1]), sys.argv[2]
    expected = {
        line.strip().replace("{version}", version)
        for line in (ROOT / "scripts/central-files.txt").read_text().splitlines()
        if line.strip() and not line.startswith("#")
    }
    with zipfile.ZipFile(zip_path) as bundle:
        names = {n for n in bundle.namelist() if not n.endswith("/")}
        contents = native_problems(bundle, names) + kar_problems(bundle, names)
    side = {n for n in names if n.endswith(SIDE_FILES + EXTRA_CHECKSUMS)}
    base = names - side
    errors = []
    errors += [f"missing from the zip: {n}" for n in sorted(expected - base)]
    errors += [f"not in scripts/central-files.txt: {n}" for n in sorted(base - expected)]
    for name in sorted(base):
        errors += [f"no {s} file for {name}" for s in SIDE_FILES if name + s not in names]
    errors += contents
    if errors:
        print(f"{zip_path} does not match scripts/central-files.txt ({len(errors)} problems):", file=sys.stderr)
        for error in errors:
            print(f"  {error}", file=sys.stderr)
        sys.exit(1)
    print(f"{zip_path} matches scripts/central-files.txt: {len(base)} files, each signed and with checksums")


if __name__ == "__main__":
    main()
