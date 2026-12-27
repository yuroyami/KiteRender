# Module kiterender-pixels-compose

The hand-off between a KiteRender pixel buffer and a Compose `ImageBitmap`, and `LiveImage` for frames that change many times per second.

It runs on Android, the JVM desktop, iOS, macOS, JS and wasmJs.

# Package io.github.yuroyami.kiterender.pixels.compose

Start here:

- [toImageBitmap][io.github.yuroyami.kiterender.pixels.compose.toImageBitmap]: one still image from a buffer. It copies the pixels.
- [toPixelBuffer][io.github.yuroyami.kiterender.pixels.compose.toPixelBuffer]: the pixels of an `ImageBitmap` as a new buffer.
- [LiveImage][io.github.yuroyami.kiterender.pixels.compose.LiveImage]: one image that takes a new frame on each write. It is experimental.
