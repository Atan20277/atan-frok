/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.widgets.WQuad;
import com.atan.frok.utils.render.color.Color;

public class WAtanQuad extends WQuad {
    public WAtanQuad(Color color) {
        super(color);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        renderer.quad(x, y, width, height, color);
    }
}
