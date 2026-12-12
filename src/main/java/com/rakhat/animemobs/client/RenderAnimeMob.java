package com.rakhat.animemobs.client;

import com.rakhat.animemobs.entity.EntityAnimeMob;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RenderAnimeMob extends RenderBiped<EntityAnimeMob> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("animemobs", "textures/entity/creeper_chan.png");
    public RenderAnimeMob(RenderManager manager) { super(manager, new ModelAnimeGirl(), 0.45F); }
    @Override protected ResourceLocation getEntityTexture(EntityAnimeMob entity) { return TEXTURE; }

    public static class ModelAnimeGirl extends ModelBiped {
        private final ModelRenderer skirt;
        public ModelAnimeGirl() {
            super(0.0F, 0.0F, 64, 64);
            this.skirt = new ModelRenderer(this, 0, 16);
            this.skirt.addBox(-4.5F, 10.0F, -2.5F, 9, 5, 5, 0.2F);
        }
        @Override
        public void render(Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
            super.render(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            this.skirt.render(scale);
        }
        @Override
        public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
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
