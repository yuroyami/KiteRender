/* Copyright 2026 yuroyami. Apache License, Version 2.0 (see LICENSE). */

package io.github.yuroyami.kiterender.surface.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitView
import io.github.yuroyami.kiterender.surface.KiteSurfaceUIView
import io.github.yuroyami.kiterender.surface.SurfaceClient

/** Hosts a [KiteSurfaceUIView]. A new [SurfaceOptions.layer] makes a new view. */
@Composable
public actual fun KiteSurface(
    client: SurfaceClient,
    modifier: Modifier,
    options: SurfaceOptions,
    overlay: (@Composable () -> Unit)?,
) {
    SurfaceWithOverlay(modifier, overlay) { surfaceModifier ->
        key(options.layer) {
            UIKitView(
                factory = { KiteSurfaceUIView(options.layer) },
                modifier = surfaceModifier,
                update = { view -> view.client = client },
                // Clearing the client sends onSurfaceGone before the view goes.
                onRelease = { view -> view.client = null },
                properties = NoTouches,
            )
        }
    }
}

// The view does nothing with touches, so Compose gets all of them.
internal val NoTouches = UIKitInteropProperties(isInteractive = false, isNativeAccessibilityEnabled = false)
