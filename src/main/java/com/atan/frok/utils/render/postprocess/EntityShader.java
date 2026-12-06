package com.atan.frok.utils.render.postprocess;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.atan.frok.mixininterface.IWorldRenderer;
import com.atan.frok.utils.render.CustomOutlineVertexConsumerProvider;
import net.minecraft.entity.Entity;

import static com.atan.frok.AtanClient.mc;

public abstract class EntityShader extends PostProcessShader {
    public final CustomOutlineVertexConsumerProvider vertexConsumerProvider;

    protected EntityShader(RenderPipeline pipeline) {
        super(pipeline);
        this.vertexConsumerProvider = new CustomOutlineVertexConsumerProvider();
    }

    public abstract boolean shouldDraw(Entity entity);

    @Override
    protected void preDraw() {
        ((IWorldRenderer) mc.worldRenderer).atan$pushEntityOutlineFramebuffer(framebuffer);
    }

    @Override
    protected void postDraw() {
        ((IWorldRenderer) mc.worldRenderer).atan$popEntityOutlineFramebuffer();
    }

    public void submitVertices() {
        submitVertices(vertexConsumerProvider::draw);
    }
}
