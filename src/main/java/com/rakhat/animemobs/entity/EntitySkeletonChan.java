package com.rakhat.animemobs.entity;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntitySkeletonChan extends EntityAnimeMob {
    public EntitySkeletonChan(World worldIn) { super(worldIn); }

    @Override public Item getFavoriteItem() { return Items.BONE; }
    @Override public String getCharacterName() { return "Скелет-тян"; }

    @Override
    public String getDialogueLine() {
        int aff = getAffection();
        if (aff < 25) return "Б-бака! Я не промахнулась, просто не хотела в тебя стрелять!";
        if (aff < 50) return "Косточка? Ладно, так уж и быть, возьму... Но не думай ничего лишнего!";
        return "Если кто-то тебя обидит — я прикрою спину. А пока... можешь прилечь.";
    }
}
