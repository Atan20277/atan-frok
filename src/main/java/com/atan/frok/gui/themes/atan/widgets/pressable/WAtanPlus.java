/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets.pressable;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.themes.atan.AtanGuiTheme;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.pressable.WPlus;

public class WAtanPlus extends WPlus implements AtanWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        AtanGuiTheme theme = theme();
        double pad = pad();
        double s = theme.scale(3);

        renderBackground(renderer, this, pressed, mouseOver);
        renderer.quad(x + pad, y + height / 2 - s / 2, width - pad * 2, s, theme.plusColor.get());
        renderer.quad(x + width / 2 - s / 2, y + pad, s, height - pad * 2, theme.plusColor.get());
    }
}
