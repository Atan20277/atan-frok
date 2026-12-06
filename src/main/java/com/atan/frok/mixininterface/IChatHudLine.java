/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

import com.mojang.authlib.GameProfile;

public interface IChatHudLine {
    String atan$getText();

    int atan$getId();

    void atan$setId(int id);

    GameProfile atan$getSender();

    void atan$setSender(GameProfile profile);
}
