package com.rakhat.animemobs.entity;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityEndermanChan extends EntityAnimeMob {
    public EntityEndermanChan(World worldIn) {
        super(worldIn);
        this.setSize(0.6F, 2.4F);
    }

    @Override public Item getFavoriteItem() { return Items.ENDER_PEARL; }
    @Override public String getCharacterName() { return "Эндермен-тян"; }

    @Override
    public String getDialogueLine() {
        int aff = getAffection();
        if (aff < 25) return "...Не смотри прямо в глаза, пожалуйста. Я телепортируюсь от смущения.";
        if (aff < 50) return "Принёс эндер-жемчуг? В Энде таких красивых не найти...";
        return "Я решила остаться в этом мире ради тебя. Можешь отдохнуть на моих коленях.";
    }
}
