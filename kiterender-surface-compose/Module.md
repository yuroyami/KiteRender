# Module kiterender-surface-compose

Shows a KiteRender surface in Compose Multiplatform.

It hosts a `SurfaceClient` or a `GlSurfaceClient` of `kiterender-surface` in the host view of the platform.

# Package io.github.yuroyami.kiterender.surface.compose

Start here:

- [KiteSurface][io.github.yuroyami.kiterender.surface.compose.KiteSurface]: hosts a `SurfaceClient`, with Compose content over it.
- [KiteGlSurface][io.github.yuroyami.kiterender.surface.compose.KiteGlSurface]: hosts a `GlSurfaceClient`. [hasGlSurface][io.github.yuroyami.kiterender.surface.compose.hasGlSurface] says if the platform has OpenGL.
- [SurfaceOptions][io.github.yuroyami.kiterender.surface.compose.SurfaceOptions]: the options of the platform host.
- On Android, `GpuImage` shows OpenGL frames as a Compose painter. It is experimental.
