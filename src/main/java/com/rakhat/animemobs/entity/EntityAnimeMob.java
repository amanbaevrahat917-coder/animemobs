package com.rakhat.animemobs.entity;

import com.rakhat.animemobs.client.GuiDialogue;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class EntityAnimeMob extends EntityCreature {
    private static final DataParameter<Integer> AFFECTION = EntityDataManager.createKey(EntityAnimeMob.class, DataSerializers.VARINT);
    private static final DataParameter<Boolean> SITTING = EntityDataManager.createKey(EntityAnimeMob.class, DataSerializers.BOOLEAN);
    private int patCooldown = 0;

    public EntityAnimeMob(World worldIn) {
        super(worldIn);
        this.setSize(0.6F, 1.8F);
    }

    @Override
    protected void initEntityAI() {
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(1, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(2, new EntityAILookIdle(this));
    }

    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataManager.register(AFFECTION, 10);
        this.dataManager.register(SITTING, false);
    }

    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(30.0D);
        this.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.28D);
    }

    public abstract Item getFavoriteItem();
    public abstract String getCharacterName();
    public abstract String getDialogueLine();

    public boolean canLapPillow() { return true; }
    public String getPatLine() { return "М-м... приятно, спасибо!"; }
    public String getHugLine() { return "Так тепло..."; }

    public int getAffection() { return this.dataManager.get(AFFECTION); }
    public void addAffection(int amount) {
        this.dataManager.set(AFFECTION, Math.max(0, Math.min(100, getAffection() + amount)));
    }

    public boolean isSitting() { return this.dataManager.get(SITTING); }
    public void setSitting(boolean sitting) {
        this.dataManager.set(SITTING, sitting);
        this.navigator.clearPath();
    }

    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (patCooldown > 0) patCooldown--;
        if (isSitting()) {
            this.motionX = 0;
            this.motionZ = 0;
            if (!this.world.isRemote && !this.getPassengers().isEmpty()) {
                Entity passenger = this.getPassengers().get(0);
                if (passenger instanceof EntityPlayer && this.ticksExisted % 40 == 0) {
                    ((EntityPlayer) passenger).addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 60, 0, true, false));
                }
            }
        } else if (!this.getPassengers().isEmpty()) {
            this.removePassengers();
        }
    }

    @Override
    protected boolean processInteract(EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (!stack.isEmpty() && stack.getItem() == getFavoriteItem()) {
            if (!this.world.isRemote) {
                if (!player.capabilities.isCreativeMode) stack.shrink(1);
                addAffection(10);
                spawnHearts();
            }
            return true;
        }
        if (this.world.isRemote && hand == EnumHand.MAIN_HAND) openDialogueGui();
        return true;
    }

    @SideOnly(Side.CLIENT)
    private void openDialogueGui() {
        Minecraft.getMinecraft().displayGuiScreen(new GuiDialogue(this));
    }

    public void patHead() {
        if (patCooldown <= 0) {
            addAffection(3);
            patCooldown = 100;
            spawnHearts();
        }
    }

    public void hugPlayer(EntityPlayer player) {
        if (getAffection() >= 40) {
            addAffection(2);
            this.getNavigator().tryMoveToEntityLiving(player, 1.1D);
            player.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 80, 0, true, false));
            spawnHearts();
        }
    }

    public void startLapPillow(EntityPlayer player) {
        if (canLapPillow() && getAffection() >= 40) {
            setSitting(true);
            player.startRiding(this, true);
        }
    }

    @Override
    public void updatePassenger(Entity passenger) {
        if (this.isPassenger(passenger)) {
            float yawRad = (float) Math.toRadians(this.renderYawOffset);
            passenger.setPosition(this.posX - Math.sin(yawRad) * 0.45D, this.posY + 0.15D, this.posZ + Math.cos(yawRad) * 0.45D);
        }
    }

    public void spawnHearts() {
        for (int i = 0; i < 6; i++) {
            this.world.spawnParticle(EnumParticleTypes.HEART, this.posX + (rand.nextDouble() - 0.5),
                    this.posY + 1.6 + rand.nextDouble() * 0.4, this.posZ + (rand.nextDouble() - 0.5), 0, 0.05, 0);
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setInteger("Affection", getAffection());
        compound.setBoolean("Sitting", isSitting());
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        this.dataManager.set(AFFECTION, compound.getInteger("Affection"));
        this.dataManager.set(SITTING, compound.getBoolean("Sitting"));
    }
}
