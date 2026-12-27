/* Copyright 2026 yuroyami. Apache License, Version 2.0 (see LICENSE). */

package io.github.yuroyami.kiterender.surface.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import io.github.yuroyami.kiterender.surface.AwtGlClient
import io.github.yuroyami.kiterender.surface.GlOptions
import io.github.yuroyami.kiterender.surface.GlSurfaceClient

/** Hosts a [io.github.yuroyami.kiterender.surface.KiteSurfaceCanvas] whose client is an [AwtGlClient]. */
@Composable
public actual fun KiteGlSurface(
    client: GlSurfaceClient,
    modifier: Modifier,
    options: SurfaceOptions,
    glOptions: GlOptions,
    overlay: (@Composable () -> Unit)?,
) {
    KiteSurface(remember(client, glOptions) { AwtGlClient(client, glOptions) }, modifier, options, overlay)
}

/** The answer of [AwtGlClient.isSupported]. */
public actual val hasGlSurface: Boolean get() = AwtGlClient.isSupported()
