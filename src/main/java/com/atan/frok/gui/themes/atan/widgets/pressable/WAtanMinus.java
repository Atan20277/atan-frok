/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets.pressable;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.pressable.WMinus;

public class WAtanMinus extends WMinus implements AtanWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double pad = pad();
        double s = theme.scale(3);

        renderBackground(renderer, this, pressed, mouseOver);
        renderer.quad(x + pad, y + height / 2 - s / 2, width - pad * 2, s, theme().minusColor.get());
    }
}
