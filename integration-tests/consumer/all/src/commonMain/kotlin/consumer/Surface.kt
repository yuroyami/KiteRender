package consumer

import io.github.yuroyami.kiterender.pixels.AlphaKind
import io.github.yuroyami.kiterender.pixels.PixelBuffer
import io.github.yuroyami.kiterender.pixels.PixelLayout
import io.github.yuroyami.kiterender.surface.SurfaceClient
import io.github.yuroyami.kiterender.surface.compose.SurfaceOptions
import io.github.yuroyami.kiterender.surface.pixels.PixelSurfaceClient

/** kiterender-surface and kiterender-surface-pixels: common code makes a client for every platform. */
fun surfaceClient(): SurfaceClient =
    PixelSurfaceClient().apply { write(PixelBuffer.allocate(8, 8, PixelLayout.ArgbInt, AlphaKind.Opaque)) }

/** kiterender-surface-compose. */
fun surfaceOptions(): SurfaceOptions = SurfaceOptions.Default
