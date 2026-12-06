/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.atan.frok.renderer.MeshUniforms;
import com.atan.frok.systems.modules.Modules;
import com.atan.frok.systems.modules.misc.InventoryTweaks;
import com.atan.frok.utils.render.postprocess.ChamsShader;
import com.atan.frok.utils.render.postprocess.OutlineUniforms;
import com.atan.frok.utils.render.postprocess.PostProcessShader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.atan.frok.AtanClient.mc;

@Mixin(RenderSystem.class)
public abstract class RenderSystemMixin {
    @Inject(method = "flipFrame", at = @At("TAIL"))
    private static void atan$flipFrame(CallbackInfo info) {
        MeshUniforms.flipFrame();
        PostProcessShader.flipFrame();
        ChamsShader.flipFrame();
        OutlineUniforms.flipFrame();

        if (Modules.get() == null || mc.player == null) return;
        if (Modules.get().get(InventoryTweaks.class).frameInput()) ((MinecraftClientAccessor) mc).atan$handleInputEvents();
    }
}
