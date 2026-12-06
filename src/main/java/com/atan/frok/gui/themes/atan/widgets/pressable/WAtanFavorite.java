/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets.pressable;

import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.pressable.WFavorite;
import com.atan.frok.utils.render.color.Color;

public class WAtanFavorite extends WFavorite implements AtanWidget {
    public WAtanFavorite(boolean checked) {
        super(checked);
    }

    @Override
    protected Color getColor() {
        return theme().favoriteColor.get();
    }
}
