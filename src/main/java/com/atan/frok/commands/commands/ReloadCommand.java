/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.commands.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.atan.frok.commands.Command;
import com.atan.frok.renderer.Fonts;
import com.atan.frok.systems.Systems;
import com.atan.frok.systems.friends.Friend;
import com.atan.frok.systems.friends.Friends;
import com.atan.frok.utils.network.Capes;
import com.atan.frok.utils.network.AtanExecutor;
import net.minecraft.command.CommandSource;

public class ReloadCommand extends Command {
    public ReloadCommand() {
        super("reload", "Reloads many systems.");
    }

    @Override
    public void build(LiteralArgumentBuilder<CommandSource> builder) {
        builder.executes(context -> {
            warning("Reloading systems, this may take a while.");

            Systems.load();
            Capes.init();
            Fonts.refresh();
            AtanExecutor.execute(() -> Friends.get().forEach(Friend::updateInfo));

            return SINGLE_SUCCESS;
        });
    }
}
