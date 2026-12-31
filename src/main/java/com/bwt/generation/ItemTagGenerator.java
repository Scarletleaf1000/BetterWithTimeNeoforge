package com.bwt.generation;

import com.bwt.blocks.BwtBlocks;
import com.bwt.items.BwtItems;
import com.bwt.tags.BwtBlockTags;
import com.bwt.tags.BwtItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class ItemTagGenerator extends FabricTagProvider.ItemTagProvider {
    @Nullable
    private final Function<TagKey<Block>, TagBuilder> blockTagBuilderProvider;

    public ItemTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture, BlockTagGenerator blockTagGenerator) {
        super(output, completableFuture, blockTagGenerator);
        this.blockTagBuilderProvider = blockTagGenerator == null ? null : blockTagGenerator::getOrCreateRawBuilder;
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        copy(BlockTags.RAILS, ItemTags.RAILS);
        copy(BlockTags.SLABS, ItemTags.SLABS);
        copy(BlockTags.DIRT, ItemTags.DIRT);
        copy(BlockTags.SOUL_FIRE_BASE_BLOCKS, ItemTags.SOUL_FIRE_BASE_BLOCKS);
        copy(BlockTags.WOOL, ItemTags.WOOL);
        copy(BwtBlockTags.BLOOD_WOOD_LOGS, BwtItemTags.BLOOD_WOOD_LOGS);
        copy(BlockTags.LOGS, ItemTags.LOGS);
        copy(BlockTags.LEAVES, ItemTags.LEAVES);
        copy(BlockTags.SAPLINGS, ItemTags.SAPLINGS);
        copy(BlockTags.PLANKS, ItemTags.PLANKS);
        copy(BlockTags.WOODEN_BUTTONS, ItemTags.WOODEN_BUTTONS);
        copy(BlockTags.WOODEN_FENCES, ItemTags.WOODEN_FENCES);
        copy(BlockTags.FENCE_GATES, ItemTags.FENCE_GATES);
        copy(BlockTags.WOODEN_PRESSURE_PLATES, ItemTags.WOODEN_PRESSURE_PLATES);
        copy(BlockTags.WOODEN_SLABS, ItemTags.WOODEN_SLABS);
        copy(BlockTags.WOODEN_STAIRS, ItemTags.WOODEN_STAIRS);
        copy(BlockTags.WOODEN_DOORS, ItemTags.WOODEN_DOORS);
        copy(BlockTags.WOODEN_TRAPDOORS, ItemTags.WOODEN_TRAPDOORS);
        copy(BwtBlockTags.WOODEN_SIDING_BLOCKS, BwtItemTags.WOODEN_SIDING_BLOCKS);
        copy(BwtBlockTags.WOODEN_MOULDING_BLOCKS, BwtItemTags.WOODEN_MOULDING_BLOCKS);
        copy(BwtBlockTags.WOODEN_CORNER_BLOCKS, BwtItemTags.WOODEN_CORNER_BLOCKS);
        copy(BwtBlockTags.SIDING_BLOCKS, BwtItemTags.SIDING_BLOCKS);
        copy(BwtBlockTags.MOULDING_BLOCKS, BwtItemTags.MOULDING_BLOCKS);
        copy(BwtBlockTags.CORNER_BLOCKS, BwtItemTags.CORNER_BLOCKS);
        copy(BwtBlockTags.WOODEN_COLUMN_BLOCKS, BwtItemTags.WOODEN_COLUMN_BLOCKS);
        copy(BwtBlockTags.COLUMN_BLOCKS, BwtItemTags.COLUMN_BLOCKS);
        copy(BwtBlockTags.WOODEN_PEDESTAL_BLOCKS, BwtItemTags.WOODEN_PEDESTAL_BLOCKS);
        copy(BwtBlockTags.PEDESTAL_BLOCKS, BwtItemTags.PEDESTAL_BLOCKS);
        copy(BwtBlockTags.WOODEN_TABLE_BLOCKS, BwtItemTags.WOODEN_TABLE_BLOCKS);
        copy(BwtBlockTags.TABLE_BLOCKS, BwtItemTags.TABLE_BLOCKS);
        copy(BwtBlockTags.VASES, BwtItemTags.VASES);
        copy(BwtBlockTags.WOOL_SLABS, BwtItemTags.WOOL_SLABS);
        copyIgnoreMissing(BwtBlockTags.NETHER_GROTH_CAN_EAT, BwtItemTags.NETHER_GROTH_CAN_EAT);

        getOrCreateTagBuilder(BwtItemTags.SAW_DUSTS).add(BwtItems.SAW_DUST.get(), BwtItems.SOUL_DUST.get());
        getOrCreateTagBuilder(BwtItemTags.MINING_CHARGE_IMMUNE)
                .forceAddTag(ConventionalItemTags.ORES)
                .forceAddTag(ConventionalItemTags.RAW_MATERIALS)
                .forceAddTag(ConventionalItemTags.REDSTONE_DUSTS)
                .forceAddTag(ConventionalItemTags.EMERALD_GEMS)
                .forceAddTag(ConventionalItemTags.LAPIS_GEMS)
                .forceAddTag(ConventionalItemTags.DIAMOND_GEMS)
                .forceAddTag(ConventionalItemTags.QUARTZ_GEMS)
                .forceAddTag(ItemTags.COALS)
                .add(Items.FLINT)
                .add(Items.ANCIENT_DEBRIS);

        getOrCreateTagBuilder(ItemTags.ARROWS).add(BwtItems.BROADHEAD_ARROW.get(), BwtItems.ROTTED_ARROW.get());

        getOrCreateTagBuilder(ItemTags.WOOL).add(BwtBlocks.COMPANION_SLAB.get().asItem());

        getOrCreateTagBuilder(ConventionalItemTags.RAW_MEAT_FOODS).add(BwtItems.WOLF_CHOP.get());
        getOrCreateTagBuilder(ConventionalItemTags.COOKED_MEAT_FOODS).add(BwtItems.COOKED_WOLF_CHOP.get());

        getOrCreateTagBuilder(ItemTags.PICKAXES).add(BwtItems.NETHERITE_MATTOCK.get());
        getOrCreateTagBuilder(ItemTags.SHOVELS).add(BwtItems.NETHERITE_MATTOCK.get());
        getOrCreateTagBuilder(ItemTags.AXES).add(BwtItems.NETHERITE_BATTLE_AXE.get());
        getOrCreateTagBuilder(ItemTags.SWORDS).add(BwtItems.NETHERITE_BATTLE_AXE.get());
        getOrCreateTagBuilder(ItemTags.BOW_ENCHANTABLE).add(BwtItems.COMPOSITE_BOW.get());

        //Blood wood blocks don't burn
        getOrCreateTagBuilder(ItemTags.NON_FLAMMABLE_WOOD).add(
                BloodWoodBlocks.SAPLING_ITEM.get(),
                BloodWoodBlocks.BUTTON.get().asItem(),
                BloodWoodBlocks.FENCE.get().asItem(),
                BloodWoodBlocks.FENCE_GATE.get().asItem(),
                BloodWoodBlocks.LEAVES.get().asItem(),
                BloodWoodBlocks.LOG.get().asItem(),
                BloodWoodBlocks.PLANKS.get().asItem(),
                BloodWoodBlocks.PRESSURE_PLATE.get().asItem(),
                BloodWoodBlocks.SLAB.get().asItem(),
                BloodWoodBlocks.STAIRS.get().asItem(),
                BloodWoodBlocks.STRIPPED_LOG.get().asItem(),
                BloodWoodBlocks.STRIPPED_WOOD.get().asItem(),
                BloodWoodBlocks.TRAPDOOR.get().asItem(),
                BloodWoodBlocks.WOOD.get().asItem(),
                BloodWoodBlocks.sidingBlock.asItem(),
                BloodWoodBlocks.mouldingBlock.asItem(),
                BloodWoodBlocks.cornerBlock.asItem(),
                BloodWoodBlocks.columnBlock.asItem(),
                BloodWoodBlocks.pedestalBlock.asItem(),
                BloodWoodBlocks.tableBlock.asItem()
        );

        addHopperFilters();
    }

    public void copyIgnoreMissing(TagKey<Block> blockTag, TagKey<Item> itemTag) {
        TagBuilder blockTagBuilder = Objects.requireNonNull(this.blockTagBuilderProvider, "Pass Block tag provider via constructor to use copy").apply(blockTag);
        TagBuilder itemTagBuilder = this.getOrCreateRawBuilder(itemTag);
        blockTagBuilder.build().stream()
                .filter(entry -> entry.verifyIfPresent(BuiltInRegistries.ITEM::containsKey, tagId -> !getOrCreateRawBuilder(TagKey.create(Registries.ITEM, tagId)).build().isEmpty()))
                .forEach(itemTagBuilder::add);
    }

    protected void addHopperFilters() {
        getOrCreateTagBuilder(BwtItemTags.STOKED_EXPLOSIVES)
                .add(
                        BwtItems.HELLFIRE_DUST.get(),
                        Items.GUNPOWDER,
                        Items.TNT
                );

        getOrCreateTagBuilder(BwtItemTags.PASSES_WICKER_FILTER)
                .add(
                        Items.BLAZE_POWDER,
                        BwtItems.COAL_DUST.get(),
                        Items.BLACK_DYE,
                        Items.BROWN_DYE,
                        Items.BLUE_DYE,
                        Items.CYAN_DYE,
                        Items.GRAY_DYE,
                        Items.GREEN_DYE,
                        Items.LIGHT_BLUE_DYE,
                        Items.LIGHT_GRAY_DYE,
                        Items.LIME_DYE,
                        Items.MAGENTA_DYE,
                        Items.ORANGE_DYE,
                        Items.PINK_DYE,
                        Items.PURPLE_DYE,
                        Items.RED_DYE,
                        Items.WHITE_DYE,
                        Items.YELLOW_DYE,
                        BwtItems.FLOUR.get(),
                        Items.GLOWSTONE_DUST,
                        BwtItems.GROUND_NETHERRACK.get(),
                        Items.GUNPOWDER,
                        BwtItems.HELLFIRE_DUST.get(),
                        Items.NETHER_WART,
                        BwtItems.POTASH.get(),
                        Items.REDSTONE,
                        Items.SAND,
                        BwtItems.SAW_DUST.get(),
                        Items.WHEAT_SEEDS,
                        Items.BEETROOT_SEEDS,
                        Items.MELON_SEEDS,
                        Items.PUMPKIN_SEEDS,
                        Items.TORCHFLOWER_SEEDS,
                        BwtItems.HEMP_SEEDS.get(),
                        BwtItems.SOUL_DUST.get(),
                        Items.SUGAR
                );

        getOrCreateTagBuilder(BwtItemTags.PASSES_SLATS_FILTER)
                .addTag(BwtItemTags.PASSES_WICKER_FILTER)
                .forceAddTag(ItemTags.TRIM_TEMPLATES)
                .add(
                        // Arcane scrolls
                        BwtItems.FABRIC.get(),
                        Items.GRAVEL,
                        BwtItems.HEMP.get(),
                        BwtItems.HEMP_FIBER.get(),
                        Items.LEATHER,
                        BwtItems.SCOURED_LEATHER.get(),
                        BwtItems.TANNED_LEATHER.get(),
                        Items.MAP,
                        Items.PAPER,
                        Items.REPEATER,
                        Items.COMPARATOR,
                        BwtItems.STRAP.get(),
                        Items.STRING,

                        Items.PRISMARINE_SHARD,
                        Items.DRIED_KELP
                );

        getOrCreateTagBuilder(BwtItemTags.PASSES_GRATE_FILTER)
                .forceAddTag(ItemTags.FLOWERS)
                .add(
                        Items.APPLE,
                        Items.GOLDEN_APPLE,
                        Items.ENCHANTED_GOLDEN_APPLE,
                        // Arcane scrolls
                        Items.BLAZE_POWDER,
                        BwtItems.BROADHEAD.get(),
                        Items.CHARCOAL,
                        Items.CLAY_BALL,
                        Items.COAL,
                        BwtItems.COAL_DUST.get(),
                        Items.COCOA_BEANS,
                        Items.COOKIE,
                        Items.DIAMOND,
                        BwtItems.DONUT.get(),
                        BwtItems.DUNG.get(),
                        Items.BLACK_DYE,
                        Items.BROWN_DYE,
                        Items.BLUE_DYE,
                        Items.CYAN_DYE,
                        Items.GRAY_DYE,
                        Items.GREEN_DYE,
                        Items.LIGHT_BLUE_DYE,
                        Items.LIGHT_GRAY_DYE,
                        Items.LIME_DYE,
                        Items.MAGENTA_DYE,
                        Items.ORANGE_DYE,
                        Items.PINK_DYE,
                        Items.PURPLE_DYE,
                        Items.RED_DYE,
                        Items.WHITE_DYE,
                        Items.YELLOW_DYE,
                        Items.EGG,
                        Items.ENDER_PEARL,
                        Items.ENDER_EYE,
                        Items.FEATHER,
                        BwtItems.FILAMENT.get(),
                        Items.FLINT,
                        BwtItems.FLOUR.get(),
                        Items.GHAST_TEAR,
                        Items.GLOWSTONE_DUST,
                        Items.GOLD_NUGGET,
                        Items.GRAVEL,
                        BwtItems.GROUND_NETHERRACK.get(),
                        Items.GUNPOWDER,
                        BwtItems.HELLFIRE_DUST.get(),
                        BwtItems.HEMP_FIBER.get(),
                        Items.INK_SAC,
                        Items.GLOW_INK_SAC,
                        Items.IRON_NUGGET,
                        BwtItems.KIBBLE.get(),
                        Items.BROWN_MUSHROOM,
                        Items.RED_MUSHROOM,
                        BwtItems.NETHERCOAL.get(),
                        Items.NETHER_STAR,
                        Items.NETHER_WART,
                        Items.PAPER,
                        BwtItems.POTASH.get(),
                        Items.REDSTONE,
                        BwtItems.REDSTONE_EYE.get(),
                        Items.SAND,
                        BwtItems.SAW_DUST.get(),
                        Items.WHEAT_SEEDS,
                        Items.BEETROOT_SEEDS,
                        Items.MELON_SEEDS,
                        Items.PUMPKIN_SEEDS,
                        Items.TORCHFLOWER_SEEDS,
                        BwtItems.HEMP_SEEDS.get(),
                        Items.SLIME_BALL,
                        Items.SNOWBALL,
                        BwtItems.SOAP.get(),
                        BwtItems.SOUL_DUST.get(),
                        Items.SPIDER_EYE,
                        Items.STRING,
                        Items.SUGAR,
                        Items.POISONOUS_POTATO,
                        Items.POTATO,
                        Items.CARROT,
                        Items.BEETROOT,

                        Items.NETHERITE_SCRAP,
                        Items.TURTLE_SCUTE,
                        Items.ARMADILLO_SCUTE,
                        Items.PRISMARINE_SHARD,
                        Items.PRISMARINE_CRYSTALS,
                        Items.NAUTILUS_SHELL,
                        Items.POPPED_CHORUS_FRUIT
            );

        getOrCreateTagBuilder(BwtItemTags.PASSES_TRAPDOOR_FILTER)
                .addTag(BwtItemTags.PASSES_GRATE_FILTER)
                .forceAddTag(ItemTags.ARROWS)
                .add(
                        BwtItems.BROADHEAD_ARROW.get(),
                        BwtItems.ROTTED_ARROW.get(),
                        BwtItems.BELT.get(),
                        Items.BLAZE_ROD,
                        Items.BONE,
                        Items.CARROT_ON_A_STICK,
                        Items.FISHING_ROD,
                        BwtItems.HAFT.get(),
                        BwtItems.ROPE.get(),
                        BwtItems.STRAP.get(),
                        Items.SUGAR_CANE,
                        Items.WHEAT,

                        Items.WARPED_FUNGUS_ON_A_STICK,
                        Items.DRIED_KELP,
                        Items.CREEPER_BANNER_PATTERN,
                        Items.FLOWER_BANNER_PATTERN,
                        Items.PIGLIN_BANNER_PATTERN,
                        Items.GLOBE_BANNER_PATTERN,
                        Items.MOJANG_BANNER_PATTERN,
                        Items.SKULL_BANNER_PATTERN
                );

        getOrCreateTagBuilder(BwtItemTags.PASSES_IRON_BARS_FILTER)
                .addTag(BwtItemTags.PASSES_GRATE_FILTER)
                .forceAddTag(ItemTags.CANDLES)
                .forceAddTag(ConventionalItemTags.POTIONS)
                .forceAddTag(ItemTags.SAPLINGS)
                .forceAddTag(ItemTags.SIGNS)
                .forceAddTag(ItemTags.DECORATED_POT_SHERDS)
                .forceAddTag(ItemTags.TRIM_TEMPLATES)
                .add(
                        BwtItems.ARMOR_PLATE.get(),
                        Items.ARROW,
                        BwtItems.BROADHEAD_ARROW.get(),
                        BwtItems.ROTTED_ARROW.get(),
                        BwtItems.BELT.get(),
                        Items.BLAZE_ROD,
                        Items.BONE,
                        Items.BOOK,
                        Items.KNOWLEDGE_BOOK,
                        Items.ENCHANTED_BOOK,
                        Items.WRITTEN_BOOK,
                        Items.EXPERIENCE_BOTTLE,
                        Items.GLASS_BOTTLE,
                        Items.HONEY_BOTTLE,
                        Items.BOWL,
                        Items.BREAD,
                        BwtItems.BREEDING_HARNESS.get(),
                        Items.BREWING_STAND,
                        Items.BRICK,
                        Items.BUCKET,
                        BwtItems.CANVAS.get(),
                        BwtBlocks.CAULDRON.get().asItem(),
                        Items.CAULDRON,
                        Items.CLOCK,
                        Items.COMPASS,
                        Items.RECOVERY_COMPASS,
                        BwtItems.CONCENTRATED_HELLFIRE.get(),
                        BwtItems.DYNAMITE.get(),
                        Items.EMERALD,
                        BwtItems.FABRIC.get(),
                        Items.FIRE_CHARGE,
                        Items.FIREWORK_ROCKET,
                        BwtItems.FOUL_FOOD.get(),
                        BwtItems.GEAR.get(),
                        Items.GLISTERING_MELON_SLICE,
                        BwtItems.GLUE.get(),
                        BwtBlocks.GRATE.get().asItem(),
                        BwtItems.HAFT.get(),
                        BwtItems.HEMP.get(),
                        Items.IRON_INGOT,
                        Items.COPPER_INGOT,
                        Items.GOLD_INGOT,
                        Items.NETHERITE_INGOT,
                        Items.LEATHER,
                        BwtItems.SCOURED_LEATHER.get(),
                        BwtItems.TANNED_LEATHER.get(),
                        Items.MAGMA_CREAM,
                        Items.MAP,
                        Items.PORKCHOP,
                        Items.COOKED_PORKCHOP,
                        Items.CHICKEN,
                        Items.COOKED_CHICKEN,
                        Items.BEEF,
                        Items.COOKED_BEEF,
                        Items.RABBIT,
                        Items.COOKED_RABBIT,
                        Items.MUTTON,
                        Items.COOKED_MUTTON,
                        Items.SALMON,
                        Items.COOKED_SALMON,
                        Items.COD,
                        Items.COOKED_COD,
                        BwtItems.WOLF_CHOP.get(),
                        BwtItems.COOKED_WOLF_CHOP.get(),
                        Items.MELON_SLICE,
                        Items.NETHER_BRICK,
                        // Nether Groth Spores
                        Items.QUARTZ,
                        BwtItems.PADDING.get(),
                        Items.PAINTING,
                        Items.PUMPKIN_PIE,
                        Items.REPEATER,
                        Items.COMPARATOR,
                        Items.REDSTONE_TORCH,
                        BwtItems.ROPE.get(),
                        Items.ROTTEN_FLESH,
                        BwtItems.SCREW.get(),
                        BwtBlocks.SLATS.get().asItem(),
                        BwtItems.SOUL_URN.get(),
                        BwtItems.STRAP.get(),
                        Items.SUGAR_CANE,
                        BwtItems.TALLOW.get(),
                        Items.TORCH,
                        Items.SOUL_TORCH,
                        // Urn
                        Items.WHEAT,
                        BwtBlocks.WICKER_PANE.get().asItem(),

                        Items.HONEYCOMB,
                        Items.RABBIT_HIDE,
                        Items.DRIED_KELP,
                        Items.AMETHYST_SHARD,
                        Items.HEART_OF_THE_SEA,
                        Items.SHULKER_SHELL,
                        Items.ECHO_SHARD,
                        Items.PHANTOM_MEMBRANE,
                        Items.DRAGON_BREATH,
                        Items.RABBIT_FOOT
                );


        getOrCreateTagBuilder(BwtItemTags.PASSES_LADDER_FILTER)
                .addTag(BwtItemTags.PASSES_IRON_BARS_FILTER)
                .forceAddTag(ItemTags.TRIMMABLE_ARMOR)
                .forceAddTag(ItemTags.BEDS)
                .forceAddTag(ItemTags.BOATS)
                .forceAddTag(ItemTags.CHEST_BOATS)
                .forceAddTag(ItemTags.DOORS)
                .forceAddTag(ConventionalItemTags.ENTITY_WATER_BUCKETS)
                .forceAddTag(ItemTags.CREEPER_DROP_MUSIC_DISCS)
                .forceAddTag(ConventionalItemTags.MUSIC_DISCS)
                .forceAddTag(ItemTags.SAPLINGS)
                .forceAddTag(ConventionalItemTags.TOOLS)
                .forceAddTag(ConventionalItemTags.BOW_TOOLS)
                .forceAddTag(ConventionalItemTags.CROSSBOW_TOOLS)
                .forceAddTag(ConventionalItemTags.SHIELD_TOOLS)
                .add(
                        Items.WRITABLE_BOOK,
                        Items.LAVA_BUCKET,
                        Items.MILK_BUCKET,
                        Items.WATER_BUCKET,
                        Items.CARROT_ON_A_STICK,
                        Items.FISHING_ROD,
                        Items.MINECART,
                        Items.HOPPER_MINECART,
                        Items.CHEST_MINECART,
                        Items.MINECART,
                        Items.TNT_MINECART,
                        Items.FURNACE_MINECART,
                        Items.SADDLE,
                        BwtItems.SAIL.get(),
                        BwtItems.WATER_WHEEL.get(),
                        BwtItems.WINDMILL.get(),
                        BwtItems.WOOD_BLADE.get(),

                        Items.ELYTRA,
                        Items.WARPED_FUNGUS_ON_A_STICK,
                        Items.SPYGLASS,
                        Items.GOAT_HORN,
                        Items.SUSPICIOUS_STEW,
                        Items.RABBIT_STEW,
                        Items.BEETROOT_SOUP,
                        // ?
                        Items.MUSHROOM_STEW,
                        Items.SHIELD,
                        Items.TOTEM_OF_UNDYING,
                        Items.CREEPER_BANNER_PATTERN,
                        Items.FLOWER_BANNER_PATTERN,
                        Items.PIGLIN_BANNER_PATTERN,
                        Items.GLOBE_BANNER_PATTERN,
                        Items.MOJANG_BANNER_PATTERN,
                        Items.SKULL_BANNER_PATTERN
                );
    }
}
