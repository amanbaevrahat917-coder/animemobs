package com.rakhat.animemobs.client;

import com.rakhat.animemobs.entity.EntityAnimeMob;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderAnimeMob extends RenderBiped<EntityAnimeMob> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("animemobs", "textures/entity/creeper_chan.png");

    public RenderAnimeMob(RenderManager manager) {
        super(manager, new ModelAnimeGirl(), 0.35F);
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityAnimeMob entity) {
        return TEXTURE;
    }

    @Override
    protected void preRenderCallback(EntityAnimeMob entity, float partialTickTime) {
        // Делаем модель чуть стройнее и уже по ширине, сохраняя нормальный рост
        GlStateManager.scale(0.85F, 0.96F, 0.82F);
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
