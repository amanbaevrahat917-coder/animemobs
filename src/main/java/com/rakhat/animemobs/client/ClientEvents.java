package com.rakhat.animemobs.client;

import com.rakhat.animemobs.entity.EntityAnimeMob;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class ClientEvents {
    @SubscribeEvent
    public void onRenderPlayerPre(RenderPlayerEvent.Pre event) {
        EntityPlayer player = event.getEntityPlayer();
        if (player.getRidingEntity() instanceof EntityAnimeMob && ((EntityAnimeMob) player.getRidingEntity()).isSitting()) {
            EntityAnimeMob mob = (EntityAnimeMob) player.getRidingEntity();
            GlStateManager.pushMatrix();
            GlStateManager.translate(event.getX(), event.getY() + 0.2F, event.getZ());
            GlStateManager.rotate(-mob.renderYawOffset, 0.0F, 1.0F, 0.0F);
            GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.translate(-event.getX(), -event.getY(), -event.getZ());
        }
    }
    @SubscribeEvent
    public void onRenderPlayerPost(RenderPlayerEvent.Post event) {
        EntityPlayer player = event.getEntityPlayer();
        if (player.getRidingEntity() instanceof EntityAnimeMob && ((EntityAnimeMob) player.getRidingEntity()).isSitting()) {
            GlStateManager.popMatrix();
        }
    }
    @SubscribeEvent
    public void onCameraSetup(EntityViewRenderEvent.CameraSetup event) {
        EntityPlayer player = Minecraft.getMinecraft().player;
        if (player != null && player.getRidingEntity() instanceof EntityAnimeMob) {
            EntityAnimeMob mob = (EntityAnimeMob) player.getRidingEntity();
            if (mob.isSitting() && Minecraft.getMinecraft().gameSettings.thirdPersonView == 0) {
                GlStateManager.translate(0.0F, 1.1F, 0.0F);
            }
        }
    }
}
