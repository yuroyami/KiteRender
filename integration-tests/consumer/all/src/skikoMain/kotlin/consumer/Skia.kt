package consumer

import io.github.yuroyami.kiterender.pixels.AlphaKind
import io.github.yuroyami.kiterender.pixels.PixelLayout
import io.github.yuroyami.kiterender.pixels.skia.toPixelBuffer
import io.github.yuroyami.kiterender.pixels.skia.toSkiaBitmap
import io.github.yuroyami.kiterender.pixels.testkit.TestPattern

/** kiterender-pixels-skia. */
fun skiaRoundTrip(): Int = TestPattern.create(PixelLayout.BgraBytes, AlphaKind.Opaque).toSkiaBitmap().toPixelBuffer().height
