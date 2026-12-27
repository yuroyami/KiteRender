# Module kiterender-pixels-testkit

Test helpers for a library that writes its own hand-off between a KiteRender pixel buffer and an image type.

Add it as a test dependency only.

# Package io.github.yuroyami.kiterender.pixels.testkit

Start here:

- [TestPattern][io.github.yuroyami.kiterender.pixels.testkit.TestPattern]: a 7 by 5 image that shows a flip, a channel swap or lost alpha.
- [assertSamePixels][io.github.yuroyami.kiterender.pixels.testkit.assertSamePixels]: compares two buffers and names the first pixel that differs.
- [checkerboard][io.github.yuroyami.kiterender.pixels.testkit.checkerboard] and [sourceOver][io.github.yuroyami.kiterender.pixels.testkit.sourceOver]: a backdrop and a reference blend for draw tests.
