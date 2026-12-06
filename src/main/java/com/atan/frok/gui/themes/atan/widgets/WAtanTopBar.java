/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets;

import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.WTopBar;
import com.atan.frok.utils.render.color.Color;

public class WAtanTopBar extends WTopBar implements AtanWidget {
    @Override
    protected Color getButtonColor(boolean pressed, boolean hovered) {
        return theme().backgroundColor.get(pressed, hovered);
    }

    @Override
    protected Color getNameColor() {
        return theme().textColor.get();
    }
}
