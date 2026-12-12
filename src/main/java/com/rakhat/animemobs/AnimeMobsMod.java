package com.rakhat.animemobs;

import com.rakhat.animemobs.client.ClientEvents;
import com.rakhat.animemobs.client.RenderAnimeMob;
import com.rakhat.animemobs.entity.*;
import com.rakhat.animemobs.network.PacketInteract;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.*;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Mod(modid = "animemobs", name = "Anime Mobs Mod", version = "1.0")
public class AnimeMobsMod {
    public static SimpleNetworkWrapper NETWORK;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        NETWORK = NetworkRegistry.INSTANCE.newSimpleChannel("animemobs");
        NETWORK.registerMessage(PacketInteract.Handler.class, PacketInteract.class, 0, Side.SERVER);

        EntityRegistry.registerModEntity(new ResourceLocation("animemobs", "creeper_chan"), EntityCreeperChan.class, "creeper_chan", 1, this, 64, 3, true, 0x0DA70B, 0x000000);
        EntityRegistry.registerModEntity(new ResourceLocation("animemobs", "enderman_chan"), EntityEndermanChan.class, "enderman_chan", 2, this, 64, 3, true, 0x161616, 0xCC00FA);
        EntityRegistry.registerModEntity(new ResourceLocation("animemobs", "skeleton_chan"), EntitySkeletonChan.class, "skeleton_chan", 3, this, 64, 3, true, 0xC1C1C1, 0x494949);
        EntityRegistry.registerModEntity(new ResourceLocation("animemobs", "zombie_chan"), EntityZombieChan.class, "zombie_chan", 4, this, 64, 3, true, 0x00AFAF, 0x799C65);

        if (event.getSide() == Side.CLIENT) registerClientRender();
    }

    @SideOnly(Side.CLIENT)
    private void registerClientRender() {
        RenderingRegistry.registerEntityRenderingHandler(EntityCreeperChan.class, RenderAnimeMob::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityEndermanChan.class, RenderAnimeMob::new);
        RenderingRegistry.registerEntityRenderingHandler(EntitySkeletonChan.class, RenderAnimeMob::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityZombieChan.class, RenderAnimeMob::new);
        MinecraftForge.EVENT_BUS.register(new ClientEvents());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onEntitySpawn(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote) return;
        Entity old = event.getEntity();
        EntityAnimeMob replacement = null;

        if (old.getClass() == EntityCreeper.class) replacement = new EntityCreeperChan(event.getWorld());
        else if (old.getClass() == EntityEnderman.class) replacement = new EntityEndermanChan(event.getWorld());
        else if (old.getClass() == EntitySkeleton.class) replacement = new EntitySkeletonChan(event.getWorld());
        else if (old.getClass() == EntityZombie.class) replacement = new EntityZombieChan(event.getWorld());

        if (replacement != null) {
            replacement.setLocationAndAngles(old.posX, old.posY, old.posZ, old.rotationYaw, old.rotationPitch);
            event.setCanceled(true);
            event.getWorld().spawnEntity(replacement);
        }
    }
}
