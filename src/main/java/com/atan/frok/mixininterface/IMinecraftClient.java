/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

import net.minecraft.client.gl.Framebuffer;

public interface IMinecraftClient {
    void atan$rightClick();

    void atan$setFramebuffer(Framebuffer framebuffer);
}
