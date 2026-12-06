/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.utils.network;

public class OnlinePlayers {
    private static long lastPingTime;

    private OnlinePlayers() {
    }

    public static void update() {
        long time = System.currentTimeMillis();

        if (time - lastPingTime > 5 * 60 * 1000) {
            AtanExecutor.execute(() -> Http.post("https://atan20277.github.io/atan-frok/api/online/ping").ignoreExceptions().send());

            lastPingTime = time;
        }
    }

    public static void leave() {
        AtanExecutor.execute(() -> Http.post("https://atan20277.github.io/atan-frok/api/online/leave").ignoreExceptions().send());
    }
}
