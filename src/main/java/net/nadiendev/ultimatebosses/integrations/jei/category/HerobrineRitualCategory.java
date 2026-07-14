package net.nadiendev.ultimatebosses.integrations.jei.category;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class HerobrineRitualCategory implements IRecipeCategory<HerobrineRitualJeiInfo> {

    // TODO: confirm this matches your @Mod("...") id in the main mod class
    public static final String MODID = "ultimatebosses";

    public static final RecipeType<HerobrineRitualJeiInfo> TYPE =
            RecipeType.create(MODID, "herobrine_ritual", HerobrineRitualJeiInfo.class);

    private static final int WIDTH = 176;
    private static final int HEIGHT = 100;

    // schematic grid: 3x3 cells, 20px each, top-left origin
    private static final int CELL = 20;
    private static final int GRID_ORIGIN_X = 12;
    private static final int GRID_ORIGIN_Y = 10;

    private static final int COLOR_GOLD = 0xFFF3C74B;
    private static final int COLOR_TORCH = 0xFFFF4A3D;
    private static final int COLOR_NETHERRACK = 0xFF6B2E20;
    private static final int COLOR_FIRE = 0xFFFF8A2B;
    private static final int COLOR_GRID_LINE = 0x55FFFFFF;

    private final IDrawable background;
    private final IDrawable icon;
    private final ItemStack fallbackSummonItem;

    public HerobrineRitualCategory(IGuiHelper guiHelper, ItemStack fallbackSummonItem) {
        this.background = guiHelper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = guiHelper.createDrawableItemStack(fallbackSummonItem);
        this.fallbackSummonItem = fallbackSummonItem;
    }

    @Override
    public RecipeType<HerobrineRitualJeiInfo> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.ultimatebosses.category.herobrine_ritual");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, HerobrineRitualJeiInfo recipe, IFocusGroup focuses) {
        ItemStack summonItem = recipe.getSummonItem().isEmpty() ? fallbackSummonItem : recipe.getSummonItem();
        // slot with the summon item, placed to the right of the schematic
        builder.addSlot(RecipeIngredientRole.CATALYST, 140, 8)
                .addItemStack(summonItem)
                .setSlotName("summon_item");
    }

    @Override
    public void draw(HerobrineRitualJeiInfo recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        Font font = Minecraft.getInstance().font;

        // 3x3 schematic, dx/dz from -1..1
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                int col = dx + 1;
                int row = dz + 1;
                int x = GRID_ORIGIN_X + col * CELL;
                int y = GRID_ORIGIN_Y + row * CELL;

                boolean isCenter = dx == 0 && dz == 0;
                boolean isFace = !isCenter && (dx == 0 || dz == 0);

                // The whole 3x3 platform (including the center) is gold at ground level.
                guiGraphics.fill(x, y, x + CELL, y + CELL, COLOR_GOLD);
                guiGraphics.renderOutline(x, y, CELL, CELL, COLOR_GRID_LINE);

                if (isFace) {
                    // redstone torch marker, small square centered in the cell
                    int m = 5;
                    guiGraphics.fill(x + m, y + m, x + CELL - m, y + CELL - m, COLOR_TORCH);
                }

                if (isCenter) {
                    // netherrack sits on top of the center gold block...
                    int m1 = 3;
                    guiGraphics.fill(x + m1, y + m1, x + CELL - m1, y + CELL - m1, COLOR_NETHERRACK);
                    // ...and fire is lit on top of that netherrack.
                    int m2 = 7;
                    guiGraphics.fill(x + m2, y + m2, x + CELL - m2, y + CELL - m2, COLOR_FIRE);
                }
            }
        }

        int textX = GRID_ORIGIN_X;
        int textY = GRID_ORIGIN_Y + 3 * CELL + 6;
        guiGraphics.drawString(font, Component.translatable("jei.ultimatebosses.category.herobrine_ritual.gold_ring"), textX, textY, 0xFFFFFF, false);
        guiGraphics.drawString(font, Component.translatable("jei.ultimatebosses.category.herobrine_ritual.center"), textX, textY + 10, 0xFFFFFF, false);
        guiGraphics.drawString(font, Component.translatable("jei.ultimatebosses.category.herobrine_ritual.torches"), textX, textY + 20, 0xFFFFFF, false);

        guiGraphics.drawString(font, Component.translatable("jei.ultimatebosses.category.herobrine_ritual.right_click"), 130, GRID_ORIGIN_Y + 18, 0xAAAAAA, false);
    }
}