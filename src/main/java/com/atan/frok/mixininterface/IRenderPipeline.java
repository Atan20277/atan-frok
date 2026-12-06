/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

public interface IRenderPipeline {
    void atan$setLineSmooth(boolean lineSmooth);

    boolean atan$getLineSmooth();
}
