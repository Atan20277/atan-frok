/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets.pressable;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.themes.atan.AtanGuiTheme;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.pressable.WConfirmedMinus;
import com.atan.frok.utils.render.color.Color;

public class WAtanConfirmedMinus extends WConfirmedMinus implements AtanWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        AtanGuiTheme theme = theme();
        double pad = pad();
        double s = theme.scale(3);

        Color outline = theme.outlineColor.get(pressed, mouseOver);
        Color fg = pressedOnce ? theme.backgroundColor.get(pressed, mouseOver) : theme().minusColor.get();
        Color bg = pressedOnce ? theme().minusColor.get() : theme.backgroundColor.get(pressed, mouseOver);

        renderBackground(renderer, this, outline, bg);
        renderer.quad(x + pad, y + height / 2 - s / 2, width - pad * 2, s, fg);
    }
}
