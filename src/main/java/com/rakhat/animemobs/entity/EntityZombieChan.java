package com.rakhat.animemobs.entity;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.World;

public class EntityZombieChan extends EntityAnimeMob {
    public EntityZombieChan(World worldIn) { super(worldIn); }

    @Override public Item getFavoriteItem() { return Items.ROTTEN_FLESH; }
    @Override public String getCharacterName() { return "Зомби-тян"; }

    @Override
    public String getDialogueLine() {
        int aff = getAffection();
        if (aff < 25) return "Ууу... Спать хочется... Не шуми так громко...";
        if (aff < 50) return "М-м, вкусняшка... Теперь у меня появились силы погулять с тобой.";
        return "С тобой так тепло и уютно... Давай просто посидим вместе.";
    }
}
