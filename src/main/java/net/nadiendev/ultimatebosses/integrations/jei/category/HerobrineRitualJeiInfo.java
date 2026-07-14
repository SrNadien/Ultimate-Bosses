package net.nadiendev.ultimatebosses.integrations.jei.category;

import net.minecraft.world.item.ItemStack;


public class HerobrineRitualJeiInfo {

    private final ItemStack summonItem;

    public HerobrineRitualJeiInfo(ItemStack summonItem) {
        this.summonItem = summonItem;
    }

    public ItemStack getSummonItem() {
        return summonItem;
    }
}