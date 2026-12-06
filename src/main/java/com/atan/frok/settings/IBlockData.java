/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.settings;

import com.atan.frok.gui.GuiTheme;
import com.atan.frok.gui.WidgetScreen;
import com.atan.frok.utils.misc.IChangeable;
import com.atan.frok.utils.misc.ICopyable;
import com.atan.frok.utils.misc.ISerializable;
import net.minecraft.block.Block;

public interface IBlockData<T extends ICopyable<T> & ISerializable<T> & IChangeable & IBlockData<T>> {
    WidgetScreen createScreen(GuiTheme theme, Block block, BlockDataSetting<T> setting);
}
