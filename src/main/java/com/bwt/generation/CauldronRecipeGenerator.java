package com.bwt.generation;

import com.bwt.blocks.BwtBlocks;
import com.bwt.items.BwtItems;
import com.bwt.recipes.cooking_pots.CauldronRecipe;
import com.bwt.recipes.cooking_pots.StokedCauldronRecipe;
import com.bwt.tags.BwtItemTags;
import com.bwt.utils.DyeUtils;
import com.bwt.utils.Id;
import com.google.common.collect.Maps;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.Util;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmokingRecipe;
import net.minecraft.world.level.ItemLike;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class CauldronRecipeGenerator extends FabricRecipeProvider {
    public CauldronRecipeGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        generateUnstoked(exporter);
        generateStoked(exporter);
    }

    private void generateUnstoked(RecipeOutput exporter) {
        generateFoods(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(BwtItems.DUNG.get()).ingredient(BwtItems.SCOURED_LEATHER.get())
                .result(BwtItems.TANNED_LEATHER.get()).markDefault().save(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(Items.GLOWSTONE_DUST).ingredient(Items.REDSTONE).ingredient(BwtItems.HEMP_FIBER.get())
                .result(BwtItems.FILAMENT.get()).group("filament").markDefault().save(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(Items.GLOWSTONE_DUST).ingredient(Items.REDSTONE).ingredient(Items.STRING)
                .result(BwtItems.FILAMENT.get()).group("filament").save(exporter, RecipeProvider.getItemName(BwtItems.FILAMENT.get()) + "_from_string");
        CauldronRecipe.JsonBuilder.create().ingredient(BwtItems.HELLFIRE_DUST.get(), 8)
                .result(BwtItems.CONCENTRATED_HELLFIRE.get()).markDefault().group("concentrated_hellfire").save(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(BwtItems.HELLFIRE_DUST.get()).ingredient(BwtItems.COAL_DUST.get()).result(BwtItems.NETHERCOAL.get(), 2)
                .markDefault().save(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(BwtItems.HELLFIRE_DUST.get(), 8).ingredient(BwtItems.POTASH.get()).result(Items.NETHER_BRICK, 8).save(exporter);
//        CauldronRecipe.JsonBuilder.create().ingredient(Items.SAND).ingredient(Items.GRAVEL).ingredient(BwtItems.SOUL_URN.get()).ingredient(Items.BUCKET)
//                .result(BwtItems.CEMENT_BUCKET.get()).markDefault().offerTo(exporter);
        CauldronRecipe.JsonBuilder.create()
                .ingredient(Items.OAK_SAPLING)
                .ingredient(Items.NETHER_WART)
                .ingredient(Items.RED_MUSHROOM)
                .ingredient(Items.BROWN_MUSHROOM)
                .ingredient(Items.CRIMSON_FUNGUS)
                .ingredient(Items.WARPED_FUNGUS)
                .ingredient(BwtItems.SOUL_URN.get(), 8)
                .result(BloodWoodBlocks.SAPLING_ITEM.get())
                .markDefault()
                .save(exporter);
        CauldronRecipe.JsonBuilder.create()
                .ingredient(Items.NETHER_WART)
                .ingredient(Items.RED_MUSHROOM)
                .ingredient(Items.BROWN_MUSHROOM)
                .ingredient(Items.MYCELIUM)
                .ingredient(BwtItems.DUNG.get())
                .ingredient(BwtItems.SOUL_URN.get(), 8)
                .result(BwtBlocks.NETHER_GROTH.get().asItem())
                .result(Items.DIRT)
                .save(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(Items.GUNPOWDER, 5).ingredient(Items.SAND, 4).result(Items.TNT).save(exporter);
        CauldronRecipe.JsonBuilder.create().ingredient(Items.CACTUS).result(Items.GREEN_DYE).save(exporter);
        BuiltInRegistries.ITEM.stream().filter(item -> item instanceof DyeItem).forEach(dyeItem -> {
            Item dyedWool = DyeUtils.WOOL_COLORS.get(((DyeItem) dyeItem).getDyeColor()).asItem();
            Item dyedWoolSlab = BwtBlocks.woolSlabBlocks.get(((DyeItem) dyeItem).getDyeColor()).asItem();
            CauldronRecipe.JsonBuilder.create().ingredient(Items.WHITE_WOOL).ingredient(dyeItem).result(dyedWool).save(exporter, RecipeProvider.getItemName(dyedWool) + "_from_cauldron_dyeing_with_" + RecipeProvider.getItemName(dyeItem));
            CauldronRecipe.JsonBuilder.create().ingredient(BwtBlocks.woolSlabBlocks.get(DyeColor.WHITE).asItem()).ingredient(dyeItem).result(dyedWoolSlab).save(exporter, RecipeProvider.getItemName(dyedWoolSlab) + "_from_cauldron_dyeing_with_" + RecipeProvider.getItemName(dyeItem));
        });
        DyeUtils.WOOL_COLORS.values().stream().map(ItemLike::asItem).forEach(woolItem ->
                CauldronRecipe.JsonBuilder.create().ingredient(woolItem).ingredient(BwtItems.POTASH.get()).result(Items.WHITE_WOOL).save(exporter, RecipeProvider.getItemName(Items.WHITE_WOOL) + "_from_cauldron_washing_" + RecipeProvider.getItemName(woolItem))
        );
        BwtBlocks.woolSlabBlocks.values().stream().map(ItemLike::asItem).forEach(woolSlabItem ->
                CauldronRecipe.JsonBuilder.create().ingredient(woolSlabItem).ingredient(BwtItems.POTASH.get()).result(Items.WHITE_WOOL).save(exporter, RecipeProvider.getItemName(Items.WHITE_WOOL) + "_from_cauldron_washing_" + RecipeProvider.getItemName(woolSlabItem))
        );
        CauldronRecipe.JsonBuilder.create().ingredient(BwtItems.SOAP.get()).ingredient(Items.STICKY_PISTON, 4).result(Items.PISTON, 4).save(exporter, Id.of("sticky_piston_washing"));
    }

    private void generateStoked(RecipeOutput exporter) {
        // Glue
        Map<Item, Integer> GLUE_AMOUNTS = Util.make(Maps.newHashMap(), map -> {
            map.put(Items.LEATHER_HELMET, 5);
            map.put(Items.LEATHER_CHESTPLATE, 8);
            map.put(Items.LEATHER_LEGGINGS, 7);
            map.put(Items.LEATHER_BOOTS, 4);
            map.put(Items.LEATHER_HORSE_ARMOR, 7);
            map.put(Items.SADDLE, 3);
            map.put(Items.LEATHER, 1);
            map.put(BwtItems.SCOURED_LEATHER.get(), 1);
            map.put(BwtItems.TANNED_LEATHER.get(), 1);
            // TODO tanned leather armor, gimp armor, breeding harness
        });
        GLUE_AMOUNTS.forEach((key, value) -> StokedCauldronRecipe.JsonBuilder.create().ingredient(key).result(BwtItems.GLUE.get(), value).save(exporter, RecipeProvider.getItemName(BwtItems.GLUE.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(key)));
        EmiDefaultsGenerator.addDefaultRecipe("/" + RecipeProvider.getItemName(BwtItems.GLUE.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.LEATHER));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.STRAP.get(), 8).result(BwtItems.GLUE.get(), 1).save(exporter, RecipeProvider.getItemName(BwtItems.GLUE.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(BwtItems.STRAP.get()));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.BELT.get(), 2).result(BwtItems.GLUE.get(), 1).save(exporter, RecipeProvider.getItemName(BwtItems.GLUE.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(BwtItems.BELT.get()));
        // Tallow
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.PORKCHOP)
                .result(BwtItems.TALLOW.get())
                .markDefault()
                .save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.PORKCHOP));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.COOKED_PORKCHOP).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.COOKED_PORKCHOP));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.WOLF_CHOP.get(), 8).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(BwtItems.WOLF_CHOP.get()));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.COOKED_WOLF_CHOP.get(), 8).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(BwtItems.COOKED_WOLF_CHOP.get()));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.BEEF, 4).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.BEEF));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.COOKED_BEEF, 4).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.COOKED_BEEF));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.MUTTON, 4).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.MUTTON));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.COOKED_MUTTON, 4).result(BwtItems.TALLOW.get()).save(exporter, RecipeProvider.getItemName(BwtItems.TALLOW.get()) + "_from_cauldron_rendering_" + RecipeProvider.getItemName(Items.COOKED_MUTTON));
        // Potash
        StokedCauldronRecipe.JsonBuilder.create().ingredient(ItemTags.LOGS).result(BwtItems.POTASH.get()).save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_logs");
        StokedCauldronRecipe.JsonBuilder.create().ingredient(ItemTags.PLANKS, 6)
                .result(BwtItems.POTASH.get())
                .markDefault()
                .save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_planks");
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItemTags.WOODEN_SIDING_BLOCKS, 12).result(BwtItems.POTASH.get()).save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_siding");
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItemTags.WOODEN_MOULDING_BLOCKS, 24).result(BwtItems.POTASH.get()).save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_moulding");
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItemTags.WOODEN_CORNER_BLOCKS, 48).result(BwtItems.POTASH.get()).save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_corners");
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.SAW_DUST.get(), 16).result(BwtItems.POTASH.get()).save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_saw_dust");
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.SOUL_DUST.get(), 16).result(BwtItems.POTASH.get()).save(exporter, RecipeProvider.getItemName(BwtItems.POTASH.get()) + "_from_cauldron_rendering_soul_dust");

        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.ARROW, 8).result(Items.FLINT, 2).result(Items.STICK).result(Items.FEATHER).save(exporter, Id.of("cauldron_rendering_arrows"));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.ROTTED_ARROW.get(), 8).result(Items.FLINT, 2).save(exporter, Id.of("cauldron_rendering_rotted_arrows"));
        StokedCauldronRecipe.JsonBuilder.create().ingredient(BwtItems.POTASH.get()).ingredient(BwtItems.TALLOW.get())
                .result(BwtItems.SOAP.get())
                .group("soap")
                .markDefault()
                .save(exporter);
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.ROTTEN_FLESH, 4).ingredient(Items.BONE_MEAL, 4).ingredient(Items.SUGAR)
                .result(BwtItems.KIBBLE.get())
                .markDefault()
                .save(exporter);
        StokedCauldronRecipe.JsonBuilder.create().ingredient(Items.BOW).result(Items.STICK, 2).result(Items.STRING, 2).save(exporter, Id.of("cauldron_bow_recycling"));
    }


    public void addNewGenericFood(Item input, Item output, RecipeOutput exporter) {
        CauldronRecipe.JsonBuilder.createFood().ingredient(input).result(output).save(exporter);
        addNewVanillaCookingRecipe(input, output, exporter);
    }

    public void addNewVanillaCookingRecipe(Item input, Item output, RecipeOutput exporter) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), RecipeCategory.FOOD, output, 0.35f, 200).unlockedBy(RecipeProvider.getHasName(input), RecipeProvider.has(input)).save(exporter);
        RecipeProvider.simpleCookingRecipe(exporter, "smoking", RecipeSerializer.SMOKING_RECIPE, SmokingRecipe::new, 100, input, output, 0.35f);
        RecipeProvider.simpleCookingRecipe(exporter, "campfire_cooking", RecipeSerializer.CAMPFIRE_COOKING_RECIPE, CampfireCookingRecipe::new, 600, input, output, 0.35f);
    }

    protected void generateFoods(RecipeOutput exporter) {
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.BEEF).result(Items.COOKED_BEEF).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.CHICKEN).result(Items.COOKED_CHICKEN).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.COD).result(Items.COOKED_COD).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.KELP).result(Items.DRIED_KELP).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.SALMON).result(Items.COOKED_SALMON).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.MUTTON).result(Items.COOKED_MUTTON).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.PORKCHOP).result(Items.COOKED_PORKCHOP).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.POTATO).result(Items.BAKED_POTATO).save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(Items.RABBIT).result(Items.COOKED_RABBIT).save(exporter);
        addNewGenericFood(BwtItems.WOLF_CHOP.get(), BwtItems.COOKED_WOLF_CHOP.get(), exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(BwtItems.FLOUR.get())
                .result(BwtItems.DONUT.get(), 4)
                .markDefault()
                .save(exporter);
        CauldronRecipe.JsonBuilder.createFood().ingredient(BwtItems.RAW_EGG.get())
                .result(BwtItems.POACHED_EGG.get())
                .markDefault()
                .save(exporter);
        addNewVanillaCookingRecipe(BwtItems.RAW_EGG.get(), BwtItems.FRIED_EGG.get(), exporter);
        CauldronRecipe.JsonBuilder.createFood()
                .ingredient(Items.MILK_BUCKET, 3)
                .ingredient(Items.SUGAR, 2)
                .ingredient(BwtItems.FLOUR.get(), 3)
                .ingredient(BwtItems.RAW_EGG.get(), 1)
                .result(Items.CAKE)
                .markDefault()
                .save(exporter);
        CauldronRecipe.JsonBuilder.createFood()
                .ingredient(BwtItems.FLOUR.get(), 2)
                .ingredient(Items.COCOA_BEANS)
                .result(Items.COOKIE, 8)
                .markDefault()
                .save(exporter);
    }
}
