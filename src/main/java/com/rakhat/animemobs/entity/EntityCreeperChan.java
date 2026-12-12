package com.rakhat.animemobs.entity;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityCreeperChan extends EntityAnimeMob {
    public EntityCreeperChan(World worldIn) { super(worldIn); }
    @Override public Item getFavoriteItem() { return Items.GUNPOWDER; }
    @Override public String getCharacterName() { return "Крипер-тян"; }
    public String getDialogueLine() {
        int aff = getAffection();
        if (aff < 25) return "Тссс... Не подходи так резко, а то я могу взорваться от смущения!";
        if (aff < 50) return "У тебя есть немного пороха? Он такой вкусный...";
        return "Рядом с тобой совсем не хочется взрываться. Можешь отдохнуть, если устал.";
    }
}
