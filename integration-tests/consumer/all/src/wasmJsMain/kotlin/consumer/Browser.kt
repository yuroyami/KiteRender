@file:OptIn(ExperimentalKiteRenderApi::class)

package consumer

import io.github.yuroyami.kiterender.pixels.AlphaKind
import io.github.yuroyami.kiterender.pixels.ExperimentalKiteRenderApi
import io.github.yuroyami.kiterender.pixels.PixelLayout
import io.github.yuroyami.kiterender.pixels.browser.toImageData
import io.github.yuroyami.kiterender.pixels.browser.toPixelBuffer
import io.github.yuroyami.kiterender.pixels.testkit.TestPattern
import org.w3c.dom.ImageData

/** kiterender-pixels-browser. The ImageData type comes from kotlinx-browser, which the module exports. */
fun browserRoundTrip(): Int {
    val image: ImageData = TestPattern.create(PixelLayout.RgbaBytes, AlphaKind.Straight).toImageData()
    return image.toPixelBuffer().width
}
