/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixininterface;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.joml.Vector3d;

@SuppressWarnings("UnusedReturnValue")
public interface IVec3d {
    Vec3d atan$set(double x, double y, double z);

    default Vec3d atan$set(Vec3i vec) {
        return atan$set(vec.getX(), vec.getY(), vec.getZ());
    }

    default Vec3d atan$set(Vector3d vec) {
        return atan$set(vec.x, vec.y, vec.z);
    }

    default Vec3d atan$set(Vec3d pos) {
        return atan$set(pos.x, pos.y, pos.z);
    }

    Vec3d atan$setXZ(double x, double z);

    Vec3d atan$setY(double y);
}
