/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets;

import com.atan.frok.gui.renderer.GuiRenderer;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.WWidget;
import com.atan.frok.gui.widgets.containers.WWindow;

public class WAtanWindow extends WWindow implements AtanWidget {
    public WAtanWindow(WWidget icon, String title) {
        super(icon, title);
    }

    @Override
    protected WHeader header(WWidget icon) {
        return new WAtanHeader(icon);
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        if (expanded || animProgress > 0) {
            renderer.quad(x, y + header.height, width, height - header.height, theme().backgroundColor.get());
        }
    }

    private class WAtanHeader extends WHeader {
        public WAtanHeader(WWidget icon) {
            super(icon);
        }

        @Override
        protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
            renderer.quad(this, theme().accentColor.get());
        }
    }
}
