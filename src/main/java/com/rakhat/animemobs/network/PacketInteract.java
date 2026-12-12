package com.rakhat.animemobs.network;

import com.rakhat.animemobs.entity.EntityAnimeMob;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketInteract implements IMessage {
    private int entityId;
    private int action;
    public PacketInteract() {}
    public PacketInteract(int entityId, int action) { this.entityId = entityId; this.action = action; }
    @Override public void fromBytes(ByteBuf buf) { this.entityId = buf.readInt(); this.action = buf.readInt(); }
    @Override public void toBytes(ByteBuf buf) { buf.writeInt(this.entityId); buf.writeInt(this.action); }

    public static class Handler implements IMessageHandler<PacketInteract, IMessage> {
        @Override
        public IMessage onMessage(PacketInteract message, MessageContext ctx) {
            EntityPlayerMP player = ctx.getServerHandler().player;
            player.getServerWorld().addScheduledTask(() -> {
                Entity entity = player.world.getEntityByID(message.entityId);
                if (entity instanceof EntityAnimeMob) {
                    EntityAnimeMob mob = (EntityAnimeMob) entity;
                    if (message.action == 0) mob.patHead();
                    else if (message.action == 1) mob.startLapPillow(player);
                    else if (message.action == 2) mob.setSitting(false);
                    else if (message.action == 3) mob.hugPlayer(player);
                }
            });
            return null;
        }
    }
}
