package net.nadiendev.ultimatebosses.registry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.nadiendev.ultimatebosses.UltimateBosses;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;


public class UBCreativeTabUwu {

    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(BuiltInRegistries.CREATIVE_MODE_TAB, UltimateBosses.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ULTIMATE_BOSSES_TAB =
            TABS.register("ultimatebosses_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + UltimateBosses.MOD_ID))
                    .icon(() -> new ItemStack(UBItems.CURSED_DIAMOND.get()))
                    .displayItems((params, output) -> {
                        for (DeferredHolder<Item, ? extends Item> entry : UBItems.ITEMS.getEntries()) {
                            output.accept(entry.get());
                        }
                    })
                    .build());
}