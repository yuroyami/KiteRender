# Module kiterender-pixels-skia

The hand-off between a KiteRender pixel buffer and a Skia `Bitmap` or `Image` of Skiko.

It runs on every platform where Skiko runs: the JVM desktop, iOS, macOS, tvOS, Linux, JS and wasmJs.

# Package io.github.yuroyami.kiterender.pixels.skia

Start here:

- [toSkiaBitmap][io.github.yuroyami.kiterender.pixels.skia.toSkiaBitmap] and [toSkiaImage][io.github.yuroyami.kiterender.pixels.skia.toSkiaImage]: a buffer as a Skia bitmap or image. Both copy the pixels.
- [toPixelBuffer][io.github.yuroyami.kiterender.pixels.skia.toPixelBuffer]: the pixels of a Skia bitmap as a new buffer.
