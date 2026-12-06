/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.settings;

import com.atan.frok.gui.GuiTheme;
import com.atan.frok.gui.WidgetScreen;
import com.atan.frok.utils.misc.ICopyable;
import com.atan.frok.utils.misc.ISerializable;

public interface IGeneric<T extends IGeneric<T>> extends ICopyable<T>, ISerializable<T> {
    WidgetScreen createScreen(GuiTheme theme, GenericSetting<T> setting);
}
