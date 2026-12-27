# Module kiterender-vector

Fills and strokes paths into pixels, in plain Kotlin, the same on every target.

A [RasterSurface][io.github.yuroyami.kiterender.vector.RasterSurface] draws paths, strokes, gradients, images and triangles into 8-bit sRGB pixels. It needs no platform
canvas. The module depends on `kiterender-pixels` and kotlin-stdlib only.

# Package io.github.yuroyami.kiterender.vector

Start here:

- [RasterSurface][io.github.yuroyami.kiterender.vector.RasterSurface]: the surface. `fill`, `stroke`, `drawPixels`, `pushClip` and `pushLayer` draw into it.
- [KitePath][io.github.yuroyami.kiterender.vector.KitePath] and `KitePath.Builder`: a path from moves, lines, curves, arcs and rectangles.
- [Paint][io.github.yuroyami.kiterender.vector.Paint] and [GradientColors][io.github.yuroyami.kiterender.vector.GradientColors]: one colour or a gradient.
- [StrokeStyle][io.github.yuroyami.kiterender.vector.StrokeStyle]: the width, the caps, the joins and the dashes of a stroke.
- [KiteMatrix][io.github.yuroyami.kiterender.vector.KiteMatrix]: moves, scales and turns a path or an image.
- [DepthScene][io.github.yuroyami.kiterender.vector.DepthScene]: triangles, lines and points that hide each other by depth.
