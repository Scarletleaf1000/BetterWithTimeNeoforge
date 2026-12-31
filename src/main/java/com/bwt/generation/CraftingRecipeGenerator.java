package com.bwt.generation;

import com.bwt.blocks.*;
import com.bwt.items.BwtItems;
import com.bwt.tags.BwtItemTags;
import com.bwt.utils.DyeUtils;
import com.bwt.utils.Id;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;

public class CraftingRecipeGenerator extends FabricRecipeProvider {
    public CraftingRecipeGenerator(FabricDataOutput generator, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(generator, registryLookup);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        generateCraftingRecipes(exporter);
        generateHighEfficiencyRecipes(exporter);
    }

    public void generateCraftingRecipes(RecipeOutput exporter) {
        generateTier1Recipes(exporter);
        generateTier2Recipes(exporter);
        generateTier3Recipes(exporter);
        generateTier4Recipes(exporter);
        generateTier5Recipes(exporter);
        generateTier6Recipes(exporter);
        generateTier7Recipes(exporter);

        generateVaseDyeingRecipes(exporter);
        generateWoolSlabRecipes(exporter);
        generateDungDyeingRecipes(exporter);
        generateCompactingRecipes(exporter);
        generateBloodWoodRecipes(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.STONE_DETECTOR_RAIL.get(), 6)
                .pattern("i i")
                .pattern("ipi")
                .pattern("iri")
                .define('i', Items.IRON_INGOT)
                .define('p', Items.STONE_PRESSURE_PLATE)
                .define('r', Items.REDSTONE)
                .unlockedBy(getHasName(Items.STONE_PRESSURE_PLATE), has(Items.STONE_PRESSURE_PLATE))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get(), 6)
                .pattern("i i")
                .pattern("ipi")
                .pattern("iri")
                .define('i', Items.IRON_INGOT)
                .define('p', BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get())
                .define('r', Items.REDSTONE)
                .unlockedBy(getHasName(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get()), has(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BwtBlocks.VINE_TRAP.get())
                .pattern("vvv")
                .define('v', Items.VINE)
                .unlockedBy(getHasName(Items.VINE), has(Items.VINE))
                .save(exporter);
        offer2x1SlabRecipes(exporter, RecipeCategory.BUILDING_BLOCKS, Blocks.DIRT, BwtBlocks.DIRT_SLAB.get(), "dirt");
        offer2x1SlabRecipes(exporter, RecipeCategory.BUILDING_BLOCKS, Blocks.GRASS_BLOCK, BwtBlocks.GRASS_SLAB.get(), "grass");
        offer2x1SlabRecipes(exporter, RecipeCategory.BUILDING_BLOCKS, Blocks.MYCELIUM, BwtBlocks.MYCELIUM_SLAB.get(), "mycelium");
        offer2x1SlabRecipes(exporter, RecipeCategory.BUILDING_BLOCKS, Blocks.PODZOL, BwtBlocks.PODZOL_SLAB.get(), "podzol");
    }

    private void generateBloodWoodRecipes(RecipeOutput exporter) {
        generateRecipes(exporter, BloodWoodBlocks.blockFamily, FeatureFlagSet.of(FeatureFlags.VANILLA));
        planksFromLog(exporter, BloodWoodBlocks.PLANKS.get(), BwtItemTags.BLOOD_WOOD_LOGS, 4);
        woodFromLogs(exporter, BloodWoodBlocks.WOOD.get(), BloodWoodBlocks.LOG.get());
        woodFromLogs(exporter, BloodWoodBlocks.STRIPPED_WOOD.get(), BloodWoodBlocks.STRIPPED_LOG.get());
    }

    private void generateCompactingRecipes(RecipeOutput exporter) {
        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, BwtItems.SOAP.get(), RecipeCategory.DECORATIONS, BwtBlocks.SOAP.get(), "soap_from_block", "soap");
        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, BwtItems.DUNG.get(), RecipeCategory.DECORATIONS, BwtBlocks.DUNG.get(), "dung_from_block", "dung");
        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, BwtItems.CONCENTRATED_HELLFIRE.get(), RecipeCategory.DECORATIONS, BwtBlocks.CONCENTRATED_HELLFIRE.get(), "concentrated_hellfire_from_block", "concentrated_hellfire");
        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, BwtItems.PADDING.get(), RecipeCategory.DECORATIONS, BwtBlocks.PADDING.get(), "padding_from_block", "padding");
        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, BwtItems.ROPE.get(), RecipeCategory.DECORATIONS, BwtBlocks.ROPE_COIL.get(), "rope_from_block", "rope");
        offer2x2BlockSlabFamily(exporter, BwtBlocks.WICKER_PANE.get(), BwtBlocks.WICKER.get(), BwtBlocks.WICKER_SLAB.get(), "wicker");
    }

    public static void offerCompacting2x2(RecipeOutput exporter, ItemLike inputItem, ItemLike outputBlock, RecipeCategory category, @Nullable String group, @Nullable String recipeId) {
        ShapedRecipeBuilder.shaped(category, outputBlock).define('#', inputItem).pattern("##").pattern("##").unlockedBy(getHasName(inputItem), has(inputItem)).group(group).save(exporter, recipeId != null ? Id.of(recipeId) : Id.of(RecipeProvider.getSimpleRecipeName(outputBlock)));
    }

    public static void offerUncompacting2x2(RecipeOutput exporter, ItemLike inputBlock, ItemLike outputItem, RecipeCategory category, @Nullable String group, @Nullable String recipeId) {
        ShapelessRecipeBuilder.shapeless(category, outputItem, 4).requires(inputBlock).group(group).unlockedBy(getHasName(inputBlock), has(inputBlock)).save(exporter, recipeId != null ? Id.of(recipeId) : Id.of(RecipeProvider.getSimpleRecipeName(outputItem)));
    }

    public static void offer2x1SlabCreating(RecipeOutput exporter, ItemLike inputBlock, ItemLike outputSlab, RecipeCategory category, @Nullable String group, @Nullable String recipeId) {
        ShapedRecipeBuilder.shaped(category, outputSlab, 4).define('#', inputBlock).pattern("##").unlockedBy(getHasName(inputBlock), has(inputBlock)).group(group).save(exporter, recipeId != null ? Id.of(recipeId) : Id.of(RecipeProvider.getSimpleRecipeName(outputSlab)));
    }

    public static void offer2x1SlabRecombining(RecipeOutput exporter, ItemLike inputSlab, ItemLike outputBlock, RecipeCategory category, @Nullable String group, @Nullable String recipeId) {
        ShapedRecipeBuilder.shaped(category, outputBlock).define('#', inputSlab).pattern("#").pattern("#").unlockedBy(getHasName(inputSlab), has(inputSlab)).group(group).save(exporter, recipeId != null ? Id.of(recipeId) : Id.of(RecipeProvider.getSimpleRecipeName(outputBlock)));
    }

    public static void offer2x1SlabUncompacting(RecipeOutput exporter, ItemLike inputSlab, ItemLike outputItem, RecipeCategory category, @Nullable String group, @Nullable String recipeId) {
        ShapelessRecipeBuilder.shapeless(category, outputItem, 2).requires(inputSlab).group(group).unlockedBy(getHasName(inputSlab), has(inputSlab)).save(exporter, recipeId != null ? Id.of(recipeId) : Id.of(RecipeProvider.getSimpleRecipeName(outputItem)));
    }

    public static void offer2x1SlabRecipes(RecipeOutput exporter, RecipeCategory category, ItemLike block, ItemLike slab, String itemGroup) {
        offer2x1SlabCreating(exporter, block, slab, category, itemGroup + "_slab", itemGroup + "_slab_from_block");
        offer2x1SlabRecombining(exporter, slab, block, category, itemGroup + "_block", itemGroup + "_block_from_slab");
    }

    public static void offer2x2BlockSlabFamily(RecipeOutput exporter, ItemLike baseItem, ItemLike block, ItemLike slab, String itemGroup) {
        offerCompacting2x2(exporter, baseItem, block, RecipeCategory.DECORATIONS, itemGroup + "_block", null);
        offerUncompacting2x2(exporter, block, baseItem, RecipeCategory.MISC, itemGroup, itemGroup + "_from_block");
        offer2x1SlabRecipes(exporter, RecipeCategory.DECORATIONS, block, slab, itemGroup);
        offer2x1SlabUncompacting(exporter, slab, baseItem, RecipeCategory.MISC, itemGroup, itemGroup + "_from_slab");
    }

    private void generateDungDyeingRecipes(RecipeOutput exporter) {
        DyeItem dung = BwtItems.DUNG.get();

        // This is a little unnecessary to declare separately, but it helps keep track of what we're doing
        VaseBlock brownVase = BwtBlocks.vaseBlocks.get(BwtItems.DUNG.get().getDyeColor());
        Block brownBed = Blocks.BROWN_BED;
        Block brownWool = Blocks.BROWN_WOOL;
        Block brownCarpet = Blocks.BROWN_CARPET;
        Block brownTerracotta = Blocks.BROWN_TERRACOTTA;
        Block brownConcretePowder = Blocks.BROWN_CONCRETE_POWDER;
        Block brownStainedGlass = Blocks.BROWN_STAINED_GLASS;
        Block brownStainedGlassPane = Blocks.BROWN_STAINED_GLASS_PANE;
        Block brownCandle = Blocks.BROWN_CANDLE;

        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, brownVase)
                .requires(dung)
                .requires(Ingredient.of(
                        DyeUtils.streamColorItemsSorted(BwtBlocks.vaseBlocks).filter(dyeable -> !dyeable.equals(brownVase)).map(ItemStack::new)
                ))
                .group("vases")
                .unlockedBy("has_needed_dye", RecipeProvider.has(dung))
                .save(exporter, Id.of("dye_" + RecipeProvider.getItemName(brownVase) + "_from_dung"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, brownCandle)
                .requires(Blocks.CANDLE)
                .requires(dung)
                .group("dyed_candle")
                .unlockedBy(RecipeProvider.getHasName(dung), RecipeProvider.has(dung))
                .save(exporter, RecipeBuilder.getDefaultRecipeId(Blocks.BROWN_CANDLE) + "_from_dung");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, brownBed)
                .requires(dung)
                .requires(Ingredient.of(Stream.of(Items.BLACK_BED, Items.BLUE_BED, Items.CYAN_BED, Items.GRAY_BED, Items.GREEN_BED, Items.LIGHT_BLUE_BED, Items.LIGHT_GRAY_BED, Items.LIME_BED, Items.MAGENTA_BED, Items.ORANGE_BED, Items.PINK_BED, Items.PURPLE_BED, Items.RED_BED, Items.YELLOW_BED, Items.WHITE_BED).map(ItemStack::new)))
                .group("bed")
                .unlockedBy(RecipeProvider.getHasName(dung), RecipeProvider.has(dung))
                .save(exporter, Id.of("dye_" + RecipeProvider.getItemName(brownBed) + "_from_dung"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, brownWool)
                .requires(dung)
                .requires(Ingredient.of(Stream.of(Items.BLACK_WOOL, Items.BLUE_WOOL, Items.CYAN_WOOL, Items.GRAY_WOOL, Items.GREEN_WOOL, Items.LIGHT_BLUE_WOOL, Items.LIGHT_GRAY_WOOL, Items.LIME_WOOL, Items.MAGENTA_WOOL, Items.ORANGE_WOOL, Items.PINK_WOOL, Items.PURPLE_WOOL, Items.RED_WOOL, Items.YELLOW_WOOL, Items.WHITE_WOOL).map(ItemStack::new)))
                .group("wool")
                .unlockedBy(RecipeProvider.getHasName(dung), RecipeProvider.has(dung))
                .save(exporter, Id.of("dye_" + RecipeProvider.getItemName(brownWool) + "_from_dung"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, brownCarpet)
                .requires(dung)
                .requires(Ingredient.of(Stream.of(Items.BLACK_CARPET, Items.BLUE_CARPET, Items.CYAN_CARPET, Items.GRAY_CARPET, Items.GREEN_CARPET, Items.LIGHT_BLUE_CARPET, Items.LIGHT_GRAY_CARPET, Items.LIME_CARPET, Items.MAGENTA_CARPET, Items.ORANGE_CARPET, Items.PINK_CARPET, Items.PURPLE_CARPET, Items.RED_CARPET, Items.YELLOW_CARPET, Items.WHITE_CARPET).map(ItemStack::new)))
                .group("carpet")
                .unlockedBy(RecipeProvider.getHasName(dung), RecipeProvider.has(dung))
                .save(exporter, Id.of("dye_" + RecipeProvider.getItemName(brownCarpet) + "_from_dung"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, brownTerracotta, 8)
                .define('#', Blocks.TERRACOTTA)
                .define('X', dung)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .group("stained_terracotta")
                .unlockedBy("has_terracotta", has(Blocks.TERRACOTTA))
                .unlockedBy(getHasName(dung), has(dung))
                .save(exporter, Id.of("dye_" + getItemName(brownTerracotta) + "_from_dung"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, brownConcretePowder, 8)
                .requires(dung)
                .requires(Blocks.SAND, 4)
                .requires(Blocks.GRAVEL, 4)
                .group("concrete_powder")
                .unlockedBy("has_sand", has(Blocks.SAND))
                .unlockedBy("has_gravel", has(Blocks.GRAVEL))
                .unlockedBy(getHasName(dung), has(dung))
                .save(exporter, Id.of("dye_" + getItemName(brownConcretePowder) + "_from_dung"));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, brownStainedGlass, 8)
                .define('#', Blocks.GLASS)
                .define('X', dung)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .group("stained_glass")
                .unlockedBy("has_glass", has(Blocks.GLASS))
                .unlockedBy(getHasName(dung), has(dung))
                .save(exporter, Id.of("dye_" + getItemName(brownStainedGlass) + "_from_dung"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, brownStainedGlassPane, 8)
                .define('#', Blocks.GLASS_PANE)
                .define('$', dung)
                .pattern("###")
                .pattern("#$#")
                .pattern("###")
                .group("stained_glass_pane")
                .unlockedBy("has_glass_pane", has(Blocks.GLASS_PANE))
                .unlockedBy(getHasName(dung), has(dung))
                .save(exporter, Id.of("dye_" + getItemName(brownStainedGlassPane) + "_from_dung"));
    }

    private void generateVaseDyeingRecipes(RecipeOutput exporter) {
        List<Item> dyes = List.copyOf(DyeUtils.DYE_COLORS_ORDERED.stream().map(DyeItem::byColor).toList());
        List<Item> vases = DyeUtils.streamColorItemsSorted(BwtBlocks.vaseBlocks).map(VaseBlock::asItem).toList();
        colorBlockWithDye(exporter, dyes, vases, "vases");
    }

    private void generateWoolSlabRecipes(RecipeOutput exporter) {
        List<Item> dyes = List.copyOf(DyeUtils.DYE_COLORS_ORDERED.stream().map(DyeItem::byColor).toList());
        List<Item> woolSlabs = DyeUtils.streamColorItemsSorted(BwtBlocks.woolSlabBlocks).map(SlabBlock::asItem).toList();
        colorBlockWithDye(exporter, dyes, woolSlabs, "wool_slabs");
        BwtBlocks.woolSlabBlocks.forEach((dyeColor, woolSlab) -> {
            Item woolBlockItem = DyeUtils.WOOL_COLORS.get(dyeColor).asItem();
            slabBuilder(RecipeCategory.BUILDING_BLOCKS, woolSlab, Ingredient.of(woolBlockItem)).unlockedBy(getHasName(woolBlockItem), has(woolBlockItem)).group("wool_slabs").save(exporter);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, woolBlockItem, 1).requires(woolSlab, 2).unlockedBy(getHasName(woolSlab), has(woolSlab)).group("wool").save(exporter, Id.of("recombine_" + BuiltInRegistries.BLOCK.getKey(woolSlab).getPath()));
        });
    }

    private void generateTier1Recipes(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.GEAR.get(), 2)
                .pattern(" s ")
                .pattern("sps")
                .pattern(" s ")
                .define('s', Items.STICK)
                .define('p', ItemTags.PLANKS)
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.HAND_CRANK.get())
                .pattern("  s")
                .pattern(" s ")
                .pattern("cgc")
                .define('s', Items.STICK)
                .define('c', ItemTags.STONE_CRAFTING_MATERIALS)
                .define('g', BwtItems.GEAR.get())
                .unlockedBy(getHasName(BwtItems.GEAR.get()), has(BwtItems.GEAR.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.MILL_STONE.get())
                .pattern("sss")
                .pattern("sss")
                .pattern("sgs")
                .define('s', Items.STONE)
                .define('g', BwtItems.GEAR.get())
                .unlockedBy(getHasName(BwtItems.GEAR.get()), has(BwtItems.GEAR.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.CAULDRON.get())
                .pattern("ibi")
                .pattern("iwi")
                .pattern("iii")
                .define('i', Items.IRON_INGOT)
                .define('b', Items.BONE)
                .define('w', Items.WATER_BUCKET)
                .unlockedBy(getHasName(Items.BONE), has(Items.BONE))
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BwtBlocks.CAULDRON.get())
                .requires(Blocks.CAULDRON)
                .requires(Items.BONE)
                .requires(Items.WATER_BUCKET)
                .unlockedBy(getHasName(Items.BONE), has(Items.BONE))
                .save(exporter, Id.of("cauldron_from_vanilla"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.LIGHT_BLOCK.get())
                .pattern(" p ")
                .pattern("pfp")
                .pattern(" r ")
                .define('p', ConventionalItemTags.GLASS_PANES)
                .define('f', BwtItems.FILAMENT.get())
                .define('r', Items.REDSTONE)
                .unlockedBy(getHasName(BwtItems.FILAMENT.get()), has(BwtItems.FILAMENT.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.FABRIC.get())
                .pattern("fff")
                .pattern("fff")
                .pattern("fff")
                .define('f', BwtItems.HEMP_FIBER.get())
                .unlockedBy(getHasName(BwtItems.HEMP_FIBER.get()), has(BwtItems.HEMP_FIBER.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.SAIL.get())
                .pattern("fff")
                .pattern("fff")
                .pattern("ppp")
                .define('f', BwtItems.FABRIC.get())
                .define('p', ItemTags.PLANKS)
                .unlockedBy(getHasName(BwtItems.FABRIC.get()), has(BwtItems.FABRIC.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.WINDMILL.get())
                .pattern(" s ")
                .pattern("s s")
                .pattern(" s ")
                .define('s', BwtItems.SAIL.get())
                .unlockedBy(getHasName(BwtItems.SAIL.get()), has(BwtItems.SAIL.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.GEAR_BOX.get())
                .pattern("pgp")
                .pattern("g g")
                .pattern("pgp")
                .define('p', ItemTags.PLANKS)
                .define('g', BwtItems.GEAR.get())
                .group("gear_box")
                .unlockedBy(getHasName(BwtItems.GEAR.get()), has(BwtItems.GEAR.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.REDSTONE_CLUTCH.get())
                .pattern("pgp")
                .pattern("grg")
                .pattern("pgp")
                .define('p', ItemTags.PLANKS)
                .define('g', BwtItems.GEAR.get())
                .define('r', Items.REDSTONE)
                .group("redstone_clutch")
                .unlockedBy(getHasName(BwtItems.GEAR.get()), has(BwtItems.GEAR.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtItems.ROPE.get())
                .pattern("fff")
                .pattern("fff")
                .define('f', BwtItems.HEMP_FIBER.get())
                .unlockedBy(getHasName(BwtItems.HEMP_FIBER.get()), has(BwtItems.HEMP_FIBER.get()))
                .group("rope")
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtItems.ROPE.get())
                .pattern("ff")
                .pattern("ff")
                .pattern("ff")
                .define('f', BwtItems.HEMP_FIBER.get())
                .unlockedBy(getHasName(BwtItems.HEMP_FIBER.get()), has(BwtItems.HEMP_FIBER.get()))
                .group("rope")
                .save(exporter, Id.of("rope_vertical"));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.AXLE.get())
                .pattern("prp")
                .define('p', ItemTags.PLANKS)
                .define('r', BwtItems.ROPE.get())
                .unlockedBy(getHasName(BwtItems.ROPE.get()), has(BwtItems.ROPE.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.ANCHOR.get())
                .pattern(" i ")
                .pattern("sss")
                .define('i', Items.IRON_INGOT)
                .define('s', Items.SMOOTH_STONE)
                .unlockedBy(getHasName(Items.SMOOTH_STONE), has(Items.SMOOTH_STONE))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Blocks.TORCH, 4)
                .pattern("X")
                .pattern("S")
                .define('X', BwtItems.NETHERCOAL.get())
                .define('S', Items.STICK)
                .unlockedBy("has_nether_coal", has(BwtItems.NETHERCOAL.get()))
                .save(exporter, Id.of("torch_from_nether_coal"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Blocks.SOUL_TORCH, 4)
                .pattern("X")
                .pattern("#")
                .pattern("S")
                .define('X', BwtItems.NETHERCOAL.get())
                .define('#', Items.STICK)
                .define('S', ItemTags.SOUL_FIRE_BASE_BLOCKS)
                .unlockedBy("has_nether_coal", has(BwtItems.NETHERCOAL.get()))
                .save(exporter, Id.of("soul_torch_from_nether_coal"));
    }

    private void generateTier2Recipes(RecipeOutput exporter) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, BwtItems.STRAP.get(), 8)
                .requires(BwtItems.TANNED_LEATHER.get())
                .unlockedBy(getHasName(BwtItems.TANNED_LEATHER.get()), has(BwtItems.TANNED_LEATHER.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.BELT.get())
                .pattern(" s ")
                .pattern("s s")
                .pattern(" s ")
                .define('s', BwtItems.STRAP.get())
                .unlockedBy(getHasName(BwtItems.STRAP.get()), has(BwtItems.STRAP.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.SAW.get())
                .pattern("iii")
                .pattern("gbg")
                .pattern("pgp")
                .define('i', Items.IRON_INGOT)
                .define('g', BwtItems.GEAR.get())
                .define('p', ItemTags.PLANKS)
                .define('b', BwtItems.BELT.get())
                .unlockedBy(getHasName(BwtItems.BELT.get()), has(BwtItems.BELT.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.GRATE.get())
                .pattern("ss")
                .pattern("ss")
                .define('s', Items.STICK)
                .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.WICKER_PANE.get())
                .pattern("ss")
                .pattern("ss")
                .define('s', Items.SUGAR_CANE)
                .unlockedBy(getHasName(Items.SUGAR_CANE), has(Items.SUGAR_CANE))
                .group("wicker")
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.SLATS.get())
                .pattern("mm")
                .pattern("mm")
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .unlockedBy("has_wooden_moulding", has(BwtItemTags.WOODEN_MOULDING_BLOCKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.PULLEY.get())
                .pattern("pip")
                .pattern("grg")
                .pattern("pip")
                .define('p', ItemTags.PLANKS)
                .define('i', Items.IRON_INGOT)
                .define('g', BwtItems.GEAR.get())
                .define('r', Items.REDSTONE)
                .unlockedBy(getHasName(BwtItems.GEAR.get()), has(BwtItems.GEAR.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.PLATFORM.get())
                .pattern("pwp")
                .pattern(" p ")
                .pattern("pwp")
                .define('p', ItemTags.PLANKS)
                .define('w', BwtBlocks.WICKER_PANE.get())
                .unlockedBy(getHasName(BwtBlocks.WICKER_PANE.get()), has(BwtBlocks.WICKER_PANE.get()))
                .save(exporter);
    }

    private void generateTier3Recipes(RecipeOutput exporter) {
        for (int i = 0; i < BwtBlocks.sidingBlocks.size(); i++) {
            SidingBlock sidingBlock = BwtBlocks.sidingBlocks.get(i);
            MouldingBlock mouldingBlock = BwtBlocks.mouldingBlocks.get(i);
            CornerBlock cornerBlock = BwtBlocks.cornerBlocks.get(i);
            ColumnBlock columnBlock = BwtBlocks.columnBlocks.get(i);
            PedestalBlock pedestalBlock = BwtBlocks.pedestalBlocks.get(i);
            TableBlock tableBlock = BwtBlocks.tableBlocks.get(i);
            if (!sidingBlock.isWood()) {
                continue;
            }
            // Wooden Mini block recombining recipes
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, sidingBlock.fullBlock)
                    .requires(sidingBlock, 2)
                    .group("planks")
                    .unlockedBy(getHasName(sidingBlock), has(sidingBlock))
                    .save(exporter, Id.of("recombine_" + BuiltInRegistries.BLOCK.getKey(sidingBlock).getPath()));
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, sidingBlock)
                    .requires(mouldingBlock, 2)
                    .group("siding")
                    .unlockedBy(getHasName(mouldingBlock), has(mouldingBlock))
                    .save(exporter, Id.of("recombine_" + BuiltInRegistries.BLOCK.getKey(mouldingBlock).getPath()));
            ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, mouldingBlock)
                    .requires(cornerBlock, 2)
                    .group("moulding")
                    .unlockedBy(getHasName(sidingBlock), has(sidingBlock))
                    .save(exporter, Id.of("recombine_" + BuiltInRegistries.BLOCK.getKey(cornerBlock).getPath()));
            // Decorative blocks
            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, columnBlock, 3)
                    .pattern("#")
                    .pattern("#")
                    .pattern("#")
                    .define('#', mouldingBlock)
                    .group("column")
                    .unlockedBy(getHasName(mouldingBlock), has(mouldingBlock))
                    .save(exporter);
            EmiDefaultsGenerator.addDefaultRecipe(columnBlock);

            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, pedestalBlock, 6)
                    .pattern(" s ")
                    .pattern("###")
                    .pattern("###")
                    .define('#', sidingBlock.fullBlock)
                    .define('s', sidingBlock)
                    .group("pedestal")
                    .unlockedBy(getHasName(sidingBlock), has(sidingBlock))
                    .save(exporter);
            EmiDefaultsGenerator.addDefaultRecipe(pedestalBlock);

            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, tableBlock, 4)
                    .pattern("sss")
                    .pattern(" m ")
                    .pattern(" m ")
                    .define('s', sidingBlock)
                    .define('m', mouldingBlock)
                    .group("table")
                    .unlockedBy(getHasName(mouldingBlock), has(mouldingBlock))
                    .save(exporter);
            EmiDefaultsGenerator.addDefaultRecipe(tableBlock);
        }

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.HOPPER.get())
                .pattern("s s")
                .pattern("gpg")
                .pattern(" c ")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('g', BwtItems.GEAR.get())
                .define('p', ItemTags.WOODEN_PRESSURE_PLATES)
                .define('c', BwtItemTags.WOODEN_CORNER_BLOCKS)
                .unlockedBy("has_wooden_corner", has(BwtItemTags.WOODEN_CORNER_BLOCKS))
                .save(exporter, "mech_hopper");
        EmiDefaultsGenerator.addDefaultRecipe(BwtBlocks.HOPPER.get());
    }

    private void generateTier4Recipes(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.HIBACHI.get())
                .pattern("hhh")
                .pattern("sfs")
                .pattern("srs")
                .define('h', BwtItems.CONCENTRATED_HELLFIRE.get())
                .define('s', Items.STONE)
                .define('f', BwtItems.FILAMENT.get())
                .define('r', Items.REDSTONE)
                .unlockedBy(getHasName(BwtItems.FILAMENT.get()), has(BwtItems.FILAMENT.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.BELLOWS.get())
                .pattern("sss")
                .pattern("lll")
                .pattern("gbg")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('l', BwtItems.TANNED_LEATHER.get())
                .define('g', BwtItems.GEAR.get())
                .define('b', BwtItems.BELT.get())
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter);
    }

    private void generateTier5Recipes(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.STICKY_PISTON)
                .pattern("G")
                .pattern("P")
                .define('G', BwtItems.GLUE.get())
                .define('P', Blocks.PISTON)
                .unlockedBy(getHasName(BwtItems.GLUE.get()), has(BwtItems.GLUE.get()))
                .save(exporter, "glued_sticky_piston");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.WOOD_BLADE.get())
                .pattern("s  ")
                .pattern("sgs")
                .pattern("s  ")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('g', BwtItems.GLUE.get())
                .unlockedBy(getHasName(BwtItems.GLUE.get()), has(BwtItems.GLUE.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.WATER_WHEEL.get())
                .pattern("bbb")
                .pattern("b b")
                .pattern("bbb")
                .define('b', BwtItems.WOOD_BLADE.get())
                .unlockedBy(getHasName(BwtItems.WOOD_BLADE.get()), has(BwtItems.WOOD_BLADE.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.TURNTABLE.get())
                .pattern("www")
                .pattern("srs")
                .pattern("sgs")
                .define('w', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('s', Items.STONE)
                .define('r', Items.REDSTONE)
                .define('g', BwtItems.GEAR.get())
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.DYNAMITE.get())
                .pattern("ph")
                .pattern("pt")
                .pattern("ps")
                .define('p', Items.PAPER)
                .define('h', BwtItems.HELLFIRE_DUST.get())
                .define('t', BwtItems.TALLOW.get())
                .define('s', BwtItemTags.SAW_DUSTS)
                .unlockedBy("has_tallow", has(BwtItems.TALLOW.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.MINING_CHARGE.get())
                .pattern("rgr")
                .pattern("ddd")
                .pattern("ddd")
                .define('r', BwtItems.ROPE.get())
                .define('g', BwtItems.GLUE.get())
                .define('d', BwtItems.DYNAMITE.get())
                .unlockedBy("has_dynamite", has(BwtItems.DYNAMITE.get()))
                .save(exporter, Id.of("mining_charge_with_glue"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.MINING_CHARGE.get())
                .pattern("rsr")
                .pattern("ddd")
                .pattern("ddd")
                .define('r', BwtItems.ROPE.get())
                .define('s', Items.SLIME_BALL)
                .define('d', BwtItems.DYNAMITE.get())
                .unlockedBy("has_dynamite", has(BwtItems.DYNAMITE.get()))
                .save(exporter, Id.of("mining_charge_with_slime"));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.SCREW_PUMP.get())
                .pattern("gGg")
                .pattern("sSs")
                .pattern("sXs")
                .define('g', BwtItems.GLUE.get())
                .define('G', BwtBlocks.GRATE.get())
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('S', BwtItems.SCREW.get())
                .define('X', BwtItems.GEAR.get())
                .unlockedBy(getHasName(BwtItems.SCREW.get()), has(BwtItems.SCREW.get()))
                .save(exporter);
    }

    private void generateTier6Recipes(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BwtBlocks.SOIL_PLANTER.get())
                .pattern("d")
                .pattern("b")
                .pattern("p")
                .define('d', Items.DIRT)
                .define('b', Items.BONE_MEAL)
                .define('p', BwtBlocks.PLANTER.get())
                .unlockedBy(getHasName(BwtBlocks.PLANTER.get()), has(BwtBlocks.PLANTER.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BwtBlocks.SOUL_SAND_PLANTER.get())
                .pattern("s")
                .pattern("p")
                .define('s', Items.SOUL_SAND)
                .define('p', BwtBlocks.PLANTER.get())
                .unlockedBy(getHasName(BwtBlocks.PLANTER.get()), has(BwtBlocks.PLANTER.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BwtBlocks.GRASS_PLANTER.get())
                .pattern("g")
                .pattern("b")
                .pattern("p")
                .define('g', Items.GRASS_BLOCK)
                .define('b', Items.BONE_MEAL)
                .define('p', BwtBlocks.PLANTER.get())
                .unlockedBy(getHasName(BwtBlocks.PLANTER.get()), has(BwtBlocks.PLANTER.get()))
                .save(exporter);
    }

    private void generateTier7Recipes(RecipeOutput exporter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.HAFT.get())
                .pattern("s")
                .pattern("g")
                .pattern("m")
                .define('s', BwtItems.STRAP.get())
                .define('g', BwtItems.GLUE.get())
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .unlockedBy(getHasName(BwtItems.GLUE.get()), has(BwtItems.GLUE.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.PADDING.get())
                .pattern(" F ")
                .pattern("fff")
                .pattern(" F ")
                .define('F', BwtItems.FABRIC.get())
                .define('f', Items.FEATHER)
                .unlockedBy(getHasName(BwtItems.FABRIC.get()), has(BwtItems.FABRIC.get()))
                .group("padding")
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.BROADHEAD_ARROW.get(), 4)
                .pattern("b")
                .pattern("m")
                .pattern("f")
                .define('b', BwtItems.BROADHEAD.get())
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .define('f', Items.FEATHER)
                .unlockedBy(getHasName(BwtItems.BROADHEAD.get()), has(BwtItems.BROADHEAD.get()))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.COMPOSITE_BOW.get())
                .pattern(" mb")
                .pattern("mbs")
                .pattern(" mb")
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .define('b', Items.BONE)
                .define('s', Items.STRING)
                .unlockedBy("has_wooden_moulding", has(BwtItemTags.WOODEN_MOULDING_BLOCKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.SOUL_FORGE.get())
                .pattern("nnn")
                .pattern(" n ")
                .pattern("nnn")
                .define('n', Items.NETHERITE_INGOT)
                .unlockedBy(getHasName(Items.NETHERITE_INGOT), has(Items.NETHERITE_INGOT))
                .save(exporter);
    }

    private ResourceLocation highEfficiencyId(ItemLike itemConvertible) {
        return Id.of(BuiltInRegistries.ITEM.getKey(itemConvertible.asItem()).withPrefix("he_").getPath());
    }

    private void generateHighEfficiencyRecipes(RecipeOutput exporter) {
        Optional<SidingBlock> stoneSiding = BwtBlocks.sidingBlocks.stream().filter(sidingBlock -> sidingBlock.fullBlock == Blocks.STONE).findAny();

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtItems.SAIL.get())
                .pattern("fff")
                .pattern("fff")
                .pattern("mmm")
                .define('f', BwtItems.FABRIC.get())
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .unlockedBy(getHasName(BwtItems.FABRIC.get()), has(BwtItems.FABRIC.get()))
                .save(exporter, highEfficiencyId(BwtItems.SAIL.get()));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, BwtBlocks.SAW.get())
                .pattern("iii")
                .pattern("gbg")
                .pattern("sgs")
                .define('i', Items.IRON_INGOT)
                .define('g', BwtItems.GEAR.get())
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('b', BwtItems.BELT.get())
                .unlockedBy(getHasName(BwtItems.BELT.get()), has(BwtItems.BELT.get()))
                .save(exporter, highEfficiencyId(BwtBlocks.SAW.get()));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.GEAR_BOX.get())
                .pattern("sgs")
                .pattern("g g")
                .pattern("sgs")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('g', BwtItems.GEAR.get())
                .group("gear_box")
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(BwtBlocks.GEAR_BOX.get()));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.REDSTONE_CLUTCH.get())
                .pattern("sgs")
                .pattern("grg")
                .pattern("sgs")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('g', BwtItems.GEAR.get())
                .define('r', Items.REDSTONE)
                .group("redstone_clutch")
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(BwtBlocks.REDSTONE_CLUTCH.get()));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.PISTON)
                .pattern("sss")
                .pattern("cic")
                .pattern("crc")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('i', Items.IRON_INGOT)
                .define('r', Items.REDSTONE)
                .define('c', Items.COBBLESTONE)
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(Items.PISTON));
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.BOOKSHELF)
                .pattern("sss")
                .pattern("bbb")
                .pattern("sss")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('b', Items.BOOK)
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(Items.BOOKSHELF));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.CHEST)
                .pattern("sss")
                .pattern("s s")
                .pattern("sss")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(Blocks.CHEST));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Blocks.NOTE_BLOCK)
                .pattern("sss")
                .pattern("srs")
                .pattern("sss")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('r', Items.REDSTONE)
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(Blocks.NOTE_BLOCK));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Blocks.JUKEBOX)
                .pattern("sss")
                .pattern("sds")
                .pattern("sss")
                .define('s', BwtItemTags.WOODEN_SIDING_BLOCKS)
                .define('d', Items.DIAMOND)
                .unlockedBy("has_wooden_siding", has(BwtItemTags.WOODEN_SIDING_BLOCKS))
                .save(exporter, highEfficiencyId(Blocks.JUKEBOX));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.LADDER, 3)
                .pattern("m m")
                .pattern("mmm")
                .pattern("m m")
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .unlockedBy("has_wooden_moulding", has(BwtItemTags.WOODEN_MOULDING_BLOCKS))
                .save(exporter, highEfficiencyId(Blocks.LADDER));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.STICK)
                .group("sticks")
                .pattern("m")
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .unlockedBy("has_wooden_moulding", has(BwtItemTags.WOODEN_MOULDING_BLOCKS))
                .save(exporter, highEfficiencyId(Items.STICK));
        stoneSiding.ifPresent(sidingBlock -> ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Blocks.REPEATER)
                .pattern("trt")
                .pattern("sss")
                .define('t', Items.REDSTONE_TORCH)
                .define('r', Items.REDSTONE)
                .define('s', sidingBlock)
                .unlockedBy(getHasName(sidingBlock), has(sidingBlock))
                .save(exporter, highEfficiencyId(Blocks.REPEATER)));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BOOK)
                .requires(BwtItems.TANNED_LEATHER.get())
                .requires(Items.PAPER, 6)
                .unlockedBy(getHasName(BwtItems.TANNED_LEATHER.get()), has(BwtItems.TANNED_LEATHER.get()))
                .save(exporter, highEfficiencyId(Items.BOOK));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Items.ITEM_FRAME, 2)
                .pattern("mmm")
                .pattern("mtm")
                .pattern("mmm")
                .define('m', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .define('t', BwtItems.TANNED_LEATHER.get())
                .unlockedBy("has_wooden_moulding", has(BwtItemTags.WOODEN_MOULDING_BLOCKS))
                .save(exporter, highEfficiencyId(Items.ITEM_FRAME));
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BwtBlocks.AXLE.get())
                .pattern("prp")
                .define('p', BwtItemTags.WOODEN_MOULDING_BLOCKS)
                .define('r', BwtItems.ROPE.get())
                .unlockedBy(getHasName(BwtItems.ROPE.get()), has(BwtItems.ROPE.get()))
                .save(exporter, highEfficiencyId(BwtBlocks.AXLE.get()));
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.BOWL, 4)
                .define('c', BwtItemTags.WOODEN_CORNER_BLOCKS)
                .pattern("c c")
                .pattern(" c ")
                .unlockedBy("has_wooden_corner", has(BwtItemTags.WOODEN_CORNER_BLOCKS))
                .save(exporter);
        BlockFamilies.getAllFamilies()
                .filter(blockFamily -> blockFamily.getRecipeGroupPrefix().orElse("").equals("wooden"))
                .forEach(blockFamily -> createHighEfficiencyBlockFamilyRecipes(blockFamily, exporter));
    }

    private void createHighEfficiencyBlockFamilyRecipe(RecipeOutput exporter, BlockFamily blockFamily, BlockFamily.Variant variant, Function<Block, RecipeBuilder> builder) {
        Optional.ofNullable(blockFamily.get(variant))
                .ifPresent(result -> builder.apply(result)
                        .group(blockFamily.getRecipeGroupPrefix().map(group -> group + "_" + variant.getRecipeGroup()).orElse(null))
                        .save(exporter, highEfficiencyId(result))
                );
    }

    private void createHighEfficiencyBlockFamilyRecipes(BlockFamily blockFamily, RecipeOutput exporter) {
        Block baseBlock = blockFamily.getBaseBlock();
        Optional<SidingBlock> optionalSidingBlock = BwtBlocks.sidingBlocks.stream().filter(siding -> siding.fullBlock == baseBlock).findFirst();
        Optional<MouldingBlock> optionalMouldingBlock = BwtBlocks.mouldingBlocks.stream().filter(siding -> siding.fullBlock == baseBlock).findFirst();
        Optional<CornerBlock> optionalCornerBlock = BwtBlocks.cornerBlocks.stream().filter(siding -> siding.fullBlock == baseBlock).findFirst();

        if (optionalSidingBlock.isEmpty() || optionalMouldingBlock.isEmpty() || optionalCornerBlock.isEmpty()) {
            return;
        }
        SidingBlock sidingBlock = optionalSidingBlock.get();
        MouldingBlock mouldingBlock = optionalMouldingBlock.get();
        CornerBlock cornerBlock = optionalCornerBlock.get();

        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.DOOR,
                door -> doorBuilder(door, Ingredient.of(sidingBlock))
                        .unlockedBy("has_siding", has(sidingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.TRAPDOOR,
                trapdoor -> trapdoorBuilder(trapdoor, Ingredient.of(sidingBlock))
                        .unlockedBy("has_siding", has(sidingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.PRESSURE_PLATE,
                pressurePlate -> ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, pressurePlate)
                        .requires(sidingBlock)
                        .unlockedBy("has_siding", has(sidingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.FENCE,
                fence -> ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, fence, 3)
                        .pattern("sms")
                        .pattern("sms")
                        .define('s', sidingBlock)
                        .define('m', mouldingBlock)
                        .unlockedBy("has_siding", has(sidingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.FENCE_GATE,
                fenceGate -> ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, fenceGate)
                        .pattern("msm")
                        .pattern("msm")
                        .define('s', sidingBlock)
                        .define('m', mouldingBlock)
                        .unlockedBy("has_siding", has(sidingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.SIGN,
                sign -> ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, sign)
                        .pattern("s")
                        .pattern("m")
                        .define('s', sidingBlock)
                        .define('m', mouldingBlock)
                        .unlockedBy("has_siding", has(sidingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.STAIRS,
                stair -> ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, stair)
                        .pattern("m ")
                        .pattern("mm")
                        .define('m', mouldingBlock)
                        .unlockedBy("has_moulding", has(mouldingBlock)));
        createHighEfficiencyBlockFamilyRecipe(exporter, blockFamily, BlockFamily.Variant.BUTTON,
                button -> ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, button)
                        .requires(cornerBlock)
                        .unlockedBy(getHasName(cornerBlock), has(cornerBlock)));
    }

}
