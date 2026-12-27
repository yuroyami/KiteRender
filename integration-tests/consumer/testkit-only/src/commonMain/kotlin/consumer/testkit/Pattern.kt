package consumer.testkit

import io.github.yuroyami.kiterender.pixels.AlphaKind
import io.github.yuroyami.kiterender.pixels.PixelBuffer
import io.github.yuroyami.kiterender.pixels.PixelLayout
import io.github.yuroyami.kiterender.pixels.testkit.TestPattern

/** PixelBuffer and PixelLayout come from kiterender-pixels, which this module reaches only through the testkit. */
fun pattern(): PixelBuffer = TestPattern.create(PixelLayout.ArgbInt, AlphaKind.Straight)
