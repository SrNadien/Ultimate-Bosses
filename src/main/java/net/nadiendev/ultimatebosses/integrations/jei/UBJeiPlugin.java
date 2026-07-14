package net.nadiendev.ultimatebosses.integrations.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.nadiendev.ultimatebosses.config.UBConfig;
import net.nadiendev.ultimatebosses.integrations.jei.category.HerobrineRitualCategory;
import net.nadiendev.ultimatebosses.integrations.jei.category.HerobrineRitualJeiInfo;

import java.util.List;

@JeiPlugin
public class UBJeiPlugin implements IModPlugin {

    private static final ResourceLocation PLUGIN_UID =
            ResourceLocation.fromNamespaceAndPath(HerobrineRitualCategory.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(
                new HerobrineRitualCategory(registration.getJeiHelpers().getGuiHelper(), resolveSummonItem())
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        HerobrineRitualJeiInfo info = new HerobrineRitualJeiInfo(resolveSummonItem());
        registration.addRecipes(HerobrineRitualCategory.TYPE, List.of(info));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(resolveSummonItem(), HerobrineRitualCategory.TYPE);
    }

    /**
     * Resolves the configured summon item the same way HerobrineAltarDetector does.
     * Falls back to an empty stack if the config id is invalid so JEI doesn't crash on startup.
     */
    private static ItemStack resolveSummonItem() {
        try {
            String summonItemId = UBConfig.HEROBRINE_SUMMON_ITEM.get();
            ResourceLocation id = ResourceLocation.parse(summonItemId);
            Item item = BuiltInRegistries.ITEM.get(id);
            return new ItemStack(item);
        } catch (Exception e) {
            return ItemStack.EMPTY;
        }
    }
}