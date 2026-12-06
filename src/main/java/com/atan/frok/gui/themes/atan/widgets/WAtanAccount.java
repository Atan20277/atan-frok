/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.gui.themes.atan.widgets;

import com.atan.frok.gui.WidgetScreen;
import com.atan.frok.gui.themes.atan.AtanWidget;
import com.atan.frok.gui.widgets.WAccount;
import com.atan.frok.systems.accounts.Account;
import com.atan.frok.utils.render.color.Color;

public class WAtanAccount extends WAccount implements AtanWidget {
    public WAtanAccount(WidgetScreen screen, Account<?> account) {
        super(screen, account);
    }

    @Override
    protected Color loggedInColor() {
        return theme().loggedInColor.get();
    }

    @Override
    protected Color accountTypeColor() {
        return theme().textSecondaryColor.get();
    }
}
