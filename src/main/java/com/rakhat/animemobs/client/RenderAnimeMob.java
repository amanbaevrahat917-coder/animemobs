package com.rakhat.animemobs.client;

import com.rakhat.animemobs.entity.*;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderAnimeMob extends RenderBiped<EntityAnimeMob> {
    private static final ResourceLocation TEX_CREEPER = new ResourceLocation("animemobs", "textures/entity/creeper_chan.png");
    private static final ResourceLocation TEX_ENDERMAN = new ResourceLocation("animemobs", "textures/entity/enderman_chan.png");
    private static final ResourceLocation TEX_SKELETON = new ResourceLocation("animemobs", "textures/entity/skeleton_chan.png");
    private static final ResourceLocation TEX_ZOMBIE = new ResourceLocation("animemobs", "textures/entity/zombie_chan.png");

    public RenderAnimeMob(RenderManager manager) {
        super(manager, new ModelAnimeGirl(), 0.35F);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityAnimeMob entity) {
        if (entity instanceof EntityEndermanChan) return TEX_ENDERMAN;
        if (entity instanceof EntitySkeletonChan) return TEX_SKELETON;
        if (entity instanceof EntityZombieChan) return TEX_ZOMBIE;
        return TEX_CREEPER;
    }

    @Override
    protected void preRenderCallback(EntityAnimeMob entity, float partialTickTime) {
        if (entity instanceof EntityEndermanChan) {
            GlStateManager.scale(0.85F, 1.25F, 0.82F);
        } else {
            GlStateManager.scale(0.85F, 0.96F, 0.82F);
        }
    }

    public static class ModelAnimeGirl extends ModelBiped {
        public ModelAnimeGirl() {
            super(0.0F, 0.0F, 64, 64);
        }

        @Override
        public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks,
                                      float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
            super.setRotationAngles(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
            if (entityIn instanceof EntityAnimeMob && ((EntityAnimeMob) entityIn).isSitting()) {
                this.bipedRightLeg.rotateAngleX = -1.45F;
                this.bipedLeftLeg.rotateAngleX = -1.45F;
                this.bipedRightLeg.rotateAngleY = 0.15F;
                this.bipedLeftLeg.rotateAngleY = -0.15F;
            }
        }
    }
}
