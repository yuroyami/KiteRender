package consumer

import io.github.yuroyami.kiterender.pixels.AlphaKind
import io.github.yuroyami.kiterender.pixels.PixelLayout
import io.github.yuroyami.kiterender.pixels.compose.toImageBitmap
import io.github.yuroyami.kiterender.pixels.compose.toPixelBuffer
import io.github.yuroyami.kiterender.pixels.converted
import io.github.yuroyami.kiterender.pixels.testkit.TestPattern

/** kiterender-pixels, kiterender-pixels-testkit and kiterender-pixels-compose. */
fun composeRoundTrip(): Int {
    val pattern = TestPattern.create(PixelLayout.RgbaBytes, AlphaKind.Straight).converted(PixelLayout.ArgbInt, AlphaKind.Premultiplied)
    return pattern.toImageBitmap().toPixelBuffer().width
}
