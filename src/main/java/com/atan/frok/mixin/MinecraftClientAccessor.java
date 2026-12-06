/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.atan.frok.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.ProfileResult;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.SocialInteractionsManager;
import net.minecraft.client.resource.ResourceReloadLogger;
import net.minecraft.client.session.ProfileKeys;
import net.minecraft.client.session.Session;
import net.minecraft.client.session.report.AbuseReportContext;
import net.minecraft.client.texture.PlayerSkinProvider;
import net.minecraft.util.ApiServices;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.concurrent.CompletableFuture;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
    @Accessor("currentFps")
    static int atan$getFps() {
        return 0;
    }

    @Mutable
    @Accessor("session")
    void atan$setSession(Session session);

    @Accessor("resourceReloadLogger")
    ResourceReloadLogger atan$getResourceReloadLogger();

    @Accessor("attackCooldown")
    int atan$getAttackCooldown();

    @Accessor("attackCooldown")
    void atan$setAttackCooldown(int attackCooldown);

    @Invoker("doAttack")
    boolean atan$leftClick();

    @Mutable
    @Accessor("profileKeys")
    void atan$setProfileKeys(ProfileKeys keys);

    @Mutable
    @Accessor("userApiService")
    void atan$setUserApiService(UserApiService apiService);

    @Mutable
    @Accessor("skinProvider")
    void atan$setSkinProvider(PlayerSkinProvider skinProvider);

    @Mutable
    @Accessor("socialInteractionsManager")
    void atan$setSocialInteractionsManager(SocialInteractionsManager socialInteractionsManager);

    @Mutable
    @Accessor("abuseReportContext")
    void atan$setAbuseReportContext(AbuseReportContext abuseReportContext);

    @Mutable
    @Accessor("gameProfileFuture")
    void atan$setGameProfileFuture(CompletableFuture<ProfileResult> future);

    @Mutable
    @Accessor("apiServices")
    void atan$setApiServices(ApiServices apiServices);

    @Invoker("handleInputEvents")
    void atan$handleInputEvents();
}
