# Module kiterender-surface

Hosts a native video or GPU surface and tells the drawing code when it comes, changes size and goes.

The drawing code implements [SurfaceClient][io.github.yuroyami.kiterender.surface.SurfaceClient], or [GlSurfaceClient][io.github.yuroyami.kiterender.surface.GlSurfaceClient] for OpenGL. Each platform has a host
view for it.

# Package io.github.yuroyami.kiterender.surface

Start here:

- [SurfaceClient][io.github.yuroyami.kiterender.surface.SurfaceClient]: the calls that a client gets, with the surface and its [SurfaceSize][io.github.yuroyami.kiterender.surface.SurfaceSize].
- [GlSurfaceClient][io.github.yuroyami.kiterender.surface.GlSurfaceClient] and [GlSurface][io.github.yuroyami.kiterender.surface.GlSurface]: the same for a client that draws with OpenGL on a render thread.
- On Android: `KiteSurfaceView`, `EglGlClient` and `EglOffscreenGl`.
- On iOS and tvOS: `KiteSurfaceUIView` and `KiteGlUIView`.
- On macOS: `KiteSurfaceNSView` and `KiteGlNSView`.
- On the JVM: `KiteSurfaceCanvas`, `AwtGlClient` and `nativeWindowHandle`.
- In the browser: `KiteSurfaceElement`.
