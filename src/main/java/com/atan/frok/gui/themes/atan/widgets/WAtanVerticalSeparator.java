/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.themes.atan.AtanGuiTheme;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.WVerticalSeparator;
import com.atan.frok.utils.render.color.Color;

public class WAtanVerticalSeparator extends WVerticalSeparator implements AtanWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        AtanGuiTheme theme = theme();
        Color colorEdges = theme.separatorEdges.get();
        Color colorCenter = theme.separatorCenter.get();

        double s = theme.scale(1);
        double offsetX = Math.round(width / 2.0);

        renderer.quad(x + offsetX, y, s, height / 2, colorEdges, colorEdges, colorCenter, colorCenter);
        renderer.quad(x + offsetX, y + height / 2, s, height / 2, colorCenter, colorCenter, colorEdges, colorEdges);
    }
}
