package com.rakhat.animemobs.entity;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntitySkeletonChan extends EntityAnimeMob {
    public EntitySkeletonChan(World worldIn) { super(worldIn); }

    @Override public Item getFavoriteItem() { return Items.BONE; }
    @Override public String getCharacterName() { return "Скелет-тян"; }
    @Override public boolean canLapPillow() { return false; }

    @Override
    public String getPatLine() {
        return "Х-хватит трогать мою голову! Причёску испортишь, дурак... Но можешь ещё секунду...";
    }

    @Override
    public String getHugLine() {
        return "Я-я не особо этого хотела! Просто ты так настаиваешь, вот и пришлось...";
    }

    @Override
    public String getDialogueLine() {
        int aff = getAffection();
        if (aff < 25) return "Ч-чего уставился?! Не подходи близко, я вообще-то опасный моб, бака!";
        if (aff < 40) return "Думаешь, притащил кость — и я сразу растаю?! ...Ладно, давай сюда, пока не передумала.";
        if (aff < 75) return "На колени?! Даже не мечтай, извращенец! Максимум... могу позволить себя обнять. И то недолго!";
        return "Н-не смотри на меня так! Я просто проверяю, не замёрз ли ты тут... Иди сюда, дурачок.";
    }
}
