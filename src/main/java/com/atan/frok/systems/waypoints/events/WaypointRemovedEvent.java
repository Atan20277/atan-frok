/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.systems.waypoints.events;

import com.atan.frok.systems.waypoints.Waypoint;

public record WaypointRemovedEvent(Waypoint waypoint) {
}
