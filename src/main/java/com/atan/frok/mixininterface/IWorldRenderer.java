/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

import net.minecraft.client.gl.Framebuffer;

public interface IWorldRenderer {
    void atan$pushEntityOutlineFramebuffer(Framebuffer framebuffer);

    void atan$popEntityOutlineFramebuffer();
}
