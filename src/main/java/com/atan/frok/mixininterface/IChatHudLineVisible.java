/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

public interface IChatHudLineVisible extends IChatHudLine {
    boolean atan$isStartOfEntry();
    void atan$setStartOfEntry(boolean start);
}
