/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets.pressable;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.renderer.packer.GuiTexture;
import com.atan.frok.gui.themes.atan.AtanGuiTheme;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.pressable.WButton;

public class WAtanButton extends WButton implements AtanWidget {
    public WAtanButton(String text, GuiTexture texture) {
        super(text, texture);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        AtanGuiTheme theme = theme();
        double pad = pad();

        renderBackground(renderer, this, pressed, mouseOver);

        if (text != null) {
            renderer.text(text, x + width / 2 - textWidth / 2, y + pad, theme.textColor.get(), false);
        }
        else {
            double ts = theme.textHeight();
            renderer.quad(x + width / 2 - ts / 2, y + pad, ts, ts, texture, theme.textColor.get());
        }
    }
}
