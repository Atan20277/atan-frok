/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

public interface ICapabilityTracker {
    boolean atan$get();

    void atan$set(boolean state);
}
