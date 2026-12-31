package com.bwt.generation;

import com.bwt.blocks.*;
import com.bwt.tags.BwtBlockTags;
import com.bwt.tags.CompatibilityTags;
import com.bwt.utils.DyeUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class BlockTagGenerator extends FabricTagProvider.BlockTagProvider {
    public BlockTagGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    public TagBuilder getOrCreateRawBuilder(TagKey<Block> tag) {
        return super.getOrCreateRawBuilder(tag);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        getOrCreateTagBuilder(BlockTags.AIR).add(
                BwtBlocks.DETECTOR_LOGIC.get(),
                BwtBlocks.LENS_BEAM.get()
        );
        getOrCreateTagBuilder(BlockTags.REPLACEABLE).add(
                BwtBlocks.DETECTOR_LOGIC.get(),
                BwtBlocks.LENS_BEAM.get()
        );
        getOrCreateTagBuilder(BlockTags.IMPERMEABLE).add(BwtBlocks.LENS_BEAM_GLASS.get());
        getOrCreateTagBuilder(ConventionalBlockTags.GLASS_BLOCKS).add(BwtBlocks.LENS_BEAM_GLASS.get());
        getOrCreateTagBuilder(BlockTags.CLIMBABLE).add(BwtBlocks.ROPE.get());
        getOrCreateTagBuilder(BlockTags.RAILS).add(BwtBlocks.STONE_DETECTOR_RAIL.get(), BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get());
        getOrCreateTagBuilder(BlockTags.PRESSURE_PLATES).add(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get());
        getOrCreateTagBuilder(BlockTags.SLABS).add(BwtBlocks.COMPANION_SLAB.get()).add(BwtBlocks.WICKER_SLAB.get());

        // Make planters behave like their corresponding blocks
        getOrCreateTagBuilder(BlockTags.DIRT).add(BwtBlocks.SOIL_PLANTER.get(), BwtBlocks.GRASS_PLANTER.get());
        getOrCreateTagBuilder(BlockTags.SOUL_FIRE_BASE_BLOCKS).add(BwtBlocks.SOUL_SAND_PLANTER.get());
        getOrCreateTagBuilder(BlockTags.SOUL_SPEED_BLOCKS).add(BwtBlocks.SOUL_SAND_PLANTER.get());
        getOrCreateTagBuilder(BwtBlockTags.CROPS_CAN_PLANT_ON).add(Blocks.FARMLAND, BwtBlocks.SOIL_PLANTER.get());
        getOrCreateTagBuilder(BwtBlockTags.SOUL_SAND_PLANTS_CAN_PLANT_ON).add(Blocks.SOUL_SAND, BwtBlocks.SOUL_SAND_PLANTER.get());
        getOrCreateTagBuilder(BwtBlockTags.DOES_NOT_TRIGGER_BUDDY).add(
                Blocks.REDSTONE_WIRE,
                Blocks.REDSTONE_TORCH,
                Blocks.REDSTONE_WALL_TORCH,
                Blocks.REPEATER,
                Blocks.COMPARATOR,
                BwtBlocks.BUDDY.get(),
                BwtBlocks.DETECTOR_LOGIC.get()
        );

        getOrCreateTagBuilder(BwtBlockTags.BLOCK_DISPENSER_INHALE_VOID)
                .add(Blocks.NETHER_PORTAL);
        getOrCreateTagBuilder(BwtBlockTags.BLOCK_DISPENSER_INHALE_NOOP)
                .add(Blocks.STRUCTURE_VOID)
                .add(Blocks.STRUCTURE_BLOCK)
                .add(Blocks.PISTON_HEAD)
                .add(Blocks.MOVING_PISTON)
                .add(Blocks.END_PORTAL)
                .forceAddTag(BlockTags.WITHER_IMMUNE)
                .forceAddTag(BlockTags.FIRE);
        getOrCreateTagBuilder(BwtBlockTags.DETECTABLE_SMALL_CROPS)
                .add(Blocks.WHEAT)
                .add(Blocks.CARROTS)
                .add(Blocks.POTATOES);
        getOrCreateTagBuilder(BwtBlockTags.TRANSFERS_ROTATION_UPWARD_OVERRIDE)
                .forceAddTag(BlockTags.STAIRS)
                .forceAddTag(BlockTags.WALLS)
                .forceAddTag(BlockTags.ANVIL)
                .add(Blocks.SOUL_SAND)
                .add(Blocks.MUD)
                .add(Blocks.HONEY_BLOCK);
        getOrCreateTagBuilder(BwtBlockTags.NETHER_GROTH_CAN_EAT)
                .add(
                        Blocks.RED_MUSHROOM,
                        Blocks.BROWN_MUSHROOM,
                        Blocks.CRIMSON_FUNGUS,
                        Blocks.WARPED_FUNGUS,
                        Blocks.WEEPING_VINES,
                        Blocks.WEEPING_VINES_PLANT,
                        Blocks.TWISTING_VINES,
                        Blocks.TWISTING_VINES_PLANT,
                        Blocks.CRIMSON_ROOTS,
                        Blocks.WARPED_ROOTS,
                        Blocks.NETHER_SPROUTS
                );
        getOrCreateTagBuilder(BlockTags.INFINIBURN_OVERWORLD).add(BwtBlocks.HIBACHI.get());
        getOrCreateTagBuilder(BlockTags.INFINIBURN_NETHER).add(BwtBlocks.HIBACHI.get());
        getOrCreateTagBuilder(BlockTags.INFINIBURN_END).add(BwtBlocks.HIBACHI.get());
        getOrCreateTagBuilder(BlockTags.FIRE).add(BwtBlocks.STOKED_FIRE.get());
        getOrCreateTagBuilder(BlockTags.WOOL).add(BwtBlocks.COMPANION_CUBE.get());
        getOrCreateTagBuilder(BwtBlockTags.WOOL_SLABS).add(BwtBlocks.COMPANION_SLAB.get());

        getOrCreateTagBuilder(BwtBlockTags.HEATS_COOKING_STATIONS).add(Blocks.FIRE);
        getOrCreateTagBuilder(BwtBlockTags.STOKES_COOKING_STATIONS).add(BwtBlocks.STOKED_FIRE.get());

        addTools();
        addMaterialInheritedBlockTags();
        addVases();
        addWoolSlabs();
        addSawTags();
        addDirtSlabCompatibilityTags();
        addBloodWoodTags();
        addModCompatibilityTags();
    }

    private void addBloodWoodTags() {
        getOrCreateTagBuilder(BwtBlockTags.BLOOD_WOOD_LOGS).add(
                BloodWoodBlocks.LOG.get(),
                BloodWoodBlocks.WOOD.get(),
                BloodWoodBlocks.STRIPPED_LOG.get(),
                BloodWoodBlocks.STRIPPED_WOOD.get()
        );
        getOrCreateTagBuilder(BwtBlockTags.BLOOD_WOOD_PLANTABLE_ON).add(
                Blocks.SOUL_SAND,
                Blocks.SOUL_SOIL,
                BwtBlocks.SOUL_SAND_PLANTER.get()
        );
        getOrCreateTagBuilder(BlockTags.LOGS).forceAddTag(BwtBlockTags.BLOOD_WOOD_LOGS);
        getOrCreateTagBuilder(BlockTags.LEAVES).add(BloodWoodBlocks.LEAVES.get());
        getOrCreateTagBuilder(BlockTags.SAPLINGS).add(BloodWoodBlocks.SAPLING.get());
        getOrCreateTagBuilder(BlockTags.PLANKS).add(BloodWoodBlocks.PLANKS.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_BUTTONS).add(BloodWoodBlocks.BUTTON.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_FENCES).add(BloodWoodBlocks.FENCE.get());
        getOrCreateTagBuilder(BlockTags.FENCE_GATES).add(BloodWoodBlocks.FENCE_GATE.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_PRESSURE_PLATES).add(BloodWoodBlocks.PRESSURE_PLATE.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_SLABS).add(BloodWoodBlocks.SLAB.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_STAIRS).add(BloodWoodBlocks.STAIRS.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_DOORS).add(BloodWoodBlocks.DOOR.get());
        getOrCreateTagBuilder(BlockTags.WOODEN_TRAPDOORS).add(BloodWoodBlocks.TRAPDOOR.get());
    }

    private void addTools() {
        Stream.of(
                BwtBlocks.sidingBlocks.stream(),
                BwtBlocks.mouldingBlocks.stream(),
                BwtBlocks.cornerBlocks.stream(),
                BwtBlocks.columnBlocks.stream(),
                BwtBlocks.pedestalBlocks.stream(),
                BwtBlocks.tableBlocks.stream()
        )
                .reduce(Stream::concat).orElseGet(Stream::empty)
                .forEach(materialInheritedBlock -> getOrCreateTagBuilder(materialInheritedBlock.isWood() ? BlockTags.MINEABLE_WITH_AXE : BlockTags.MINEABLE_WITH_PICKAXE).add(materialInheritedBlock));

        getOrCreateTagBuilder(BwtBlockTags.MATTOCK_MINEABLE).forceAddTag(BlockTags.MINEABLE_WITH_PICKAXE).forceAddTag(BlockTags.MINEABLE_WITH_SHOVEL);
        getOrCreateTagBuilder(BwtBlockTags.BATTLEAXE_MINEABLE).forceAddTag(BlockTags.MINEABLE_WITH_AXE).forceAddTag(BlockTags.SWORD_EFFICIENT);
        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BwtBlocks.ANCHOR.get())
                .add(BwtBlocks.BLOCK_DISPENSER.get())
                .add(BwtBlocks.BUDDY.get())
                .add(BwtBlocks.CAULDRON.get())
                .add(BwtBlocks.CONCENTRATED_HELLFIRE.get())
                .add(BwtBlocks.CRUCIBLE.get())
                .add(BwtBlocks.DETECTOR.get())
                .add(BwtBlocks.HAND_CRANK.get())
                .add(BwtBlocks.HIBACHI.get())
//                .add(BwtBlocks.infernalEnchanterBlock)
                .add(BwtBlocks.KILN.get())
                .add(BwtBlocks.LENS.get())
                .add(BwtBlocks.LIGHT_BLOCK.get())
                .add(BwtBlocks.MILL_STONE.get())
                .add(BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get())
                .add(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get())
//                .add(BwtBlocks.pedestalBlock)
                .add(BwtBlocks.PLANTER.get())
                .add(BwtBlocks.ROPE.get())
                .add(BwtBlocks.SOAP.get())
                .add(BwtBlocks.SOIL_PLANTER.get())
                .add(BwtBlocks.SOUL_FORGE.get())
                .add(BwtBlocks.SOUL_SAND_PLANTER.get())
                .add(BwtBlocks.GRASS_PLANTER.get())
                .add(BwtBlocks.STONE_DETECTOR_RAIL.get())
                .add(BwtBlocks.TURNTABLE.get())
                .add(BwtBlocks.URN.get());

        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(BwtBlocks.DUNG.get())
                .add(BwtBlocks.UNFIRED_DECORATED_POT.get())
                .add(BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get())
                .add(BwtBlocks.UNFIRED_CRUCIBLE.get())
                .add(BwtBlocks.UNFIRED_PLANTER.get())
                .add(BwtBlocks.UNFIRED_VASE.get())
                .add(BwtBlocks.UNFIRED_URN.get())
                .add(BwtBlocks.UNFIRED_FLOWER_POT.get())
                .add(BwtBlocks.DIRT_SLAB.get())
                .add(BwtBlocks.DIRT_PATH_SLAB.get())
                .add(BwtBlocks.GRASS_SLAB.get())
                .add(BwtBlocks.MYCELIUM_SLAB.get())
                .add(BwtBlocks.PODZOL_SLAB.get());

        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(BwtBlocks.AXLE.get())
                .add(BwtBlocks.AXLE_POWER_SOURCE.get())
                .add(BwtBlocks.BELLOWS.get())
                .add(BloodWoodBlocks.LOG.get())
                .add(BloodWoodBlocks.STRIPPED_LOG.get())
                .add(BloodWoodBlocks.WOOD.get())
                .add(BloodWoodBlocks.STRIPPED_WOOD.get())
                .add(BloodWoodBlocks.PLANKS.get())
                .add(BloodWoodBlocks.BUTTON.get())
                .add(BloodWoodBlocks.FENCE.get())
                .add(BloodWoodBlocks.FENCE_GATE.get())
                .add(BloodWoodBlocks.PRESSURE_PLATE.get())
                .add(BloodWoodBlocks.SLAB.get())
                .add(BloodWoodBlocks.STAIRS.get())
                .add(BloodWoodBlocks.DOOR.get())
                .add(BloodWoodBlocks.TRAPDOOR.get())
                .add(BwtBlocks.GEAR_BOX.get())
                .add(BwtBlocks.REDSTONE_CLUTCH.get())
                .add(BwtBlocks.GRATE.get())
                .add(BwtBlocks.HOPPER.get())
                .add(BwtBlocks.PLATFORM.get())
                .add(BwtBlocks.PULLEY.get())
                .add(BwtBlocks.ROPE.get())
                .add(BwtBlocks.ROPE_COIL.get())
                .add(BwtBlocks.SAW.get())
                .add(BwtBlocks.SLATS.get())
                .add(BwtBlocks.SOAP.get())
                .add(BwtBlocks.SCREW_PUMP.get())
//                .add(BwtBlocks.tableBlock)
                .add(BwtBlocks.WICKER.get())
                .add(BwtBlocks.WICKER_SLAB.get())
                .add(BwtBlocks.WICKER_PANE.get());

        getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE)
                .add(BloodWoodBlocks.LEAVES.get())
                .add(BwtBlocks.PADDING.get());

        // Where do these go?
//        .add(BwtBlocks.MINING_CHARGE.get())
//        .add(BwtBlocks.netherGrothBlock)
//        .add(BwtBlocks.stakeBlock)

        getOrCreateTagBuilder(BlockTags.SWORD_EFFICIENT).add(BwtBlocks.ROPE.get(), BwtBlocks.HEMP_CROP.get());
    }

    protected void addMaterialInheritedBlockTags() {
        FabricTagBuilder woodenSidingBuilder = getOrCreateTagBuilder(BwtBlockTags.WOODEN_SIDING_BLOCKS);
        FabricTagBuilder woodenMouldingBuilder = getOrCreateTagBuilder(BwtBlockTags.WOODEN_MOULDING_BLOCKS);
        FabricTagBuilder woodenCornerBuilder = getOrCreateTagBuilder(BwtBlockTags.WOODEN_CORNER_BLOCKS);
        FabricTagBuilder sidingBuilder = getOrCreateTagBuilder(BwtBlockTags.SIDING_BLOCKS);
        FabricTagBuilder mouldingBuilder = getOrCreateTagBuilder(BwtBlockTags.MOULDING_BLOCKS);
        FabricTagBuilder cornerBuilder = getOrCreateTagBuilder(BwtBlockTags.CORNER_BLOCKS);
        FabricTagBuilder woodenColumnBuilder = getOrCreateTagBuilder(BwtBlockTags.WOODEN_COLUMN_BLOCKS);
        FabricTagBuilder woodenPedestalBuilder = getOrCreateTagBuilder(BwtBlockTags.WOODEN_PEDESTAL_BLOCKS);
        FabricTagBuilder woodenTableBuilder = getOrCreateTagBuilder(BwtBlockTags.WOODEN_TABLE_BLOCKS);
        FabricTagBuilder columnBuilder = getOrCreateTagBuilder(BwtBlockTags.COLUMN_BLOCKS);
        FabricTagBuilder pedestalBuilder = getOrCreateTagBuilder(BwtBlockTags.PEDESTAL_BLOCKS);
        FabricTagBuilder tableBuilder = getOrCreateTagBuilder(BwtBlockTags.TABLE_BLOCKS);
        BwtBlocks.sidingBlocks.stream().filter(MaterialInheritedBlock::isWood).forEach(woodenSidingBuilder::add);
        BwtBlocks.mouldingBlocks.stream().filter(MaterialInheritedBlock::isWood).forEach(woodenMouldingBuilder::add);
        BwtBlocks.cornerBlocks.stream().filter(MaterialInheritedBlock::isWood).forEach(woodenCornerBuilder::add);
        BwtBlocks.columnBlocks.stream().filter(MaterialInheritedBlock::isWood).forEach(woodenColumnBuilder::add);
        BwtBlocks.pedestalBlocks.stream().filter(MaterialInheritedBlock::isWood).forEach(woodenPedestalBuilder::add);
        BwtBlocks.tableBlocks.stream().filter(MaterialInheritedBlock::isWood).forEach(woodenTableBuilder::add);
        sidingBuilder.addTag(BwtBlockTags.WOODEN_SIDING_BLOCKS);
        mouldingBuilder.addTag(BwtBlockTags.WOODEN_MOULDING_BLOCKS);
        cornerBuilder.addTag(BwtBlockTags.WOODEN_CORNER_BLOCKS);
        columnBuilder.addTag(BwtBlockTags.WOODEN_COLUMN_BLOCKS);
        pedestalBuilder.addTag(BwtBlockTags.WOODEN_PEDESTAL_BLOCKS);
        tableBuilder.addTag(BwtBlockTags.WOODEN_TABLE_BLOCKS);
        BwtBlocks.sidingBlocks.stream().filter(Predicate.not(MaterialInheritedBlock::isWood)).forEach(sidingBuilder::add);
        BwtBlocks.mouldingBlocks.stream().filter(Predicate.not(MaterialInheritedBlock::isWood)).forEach(mouldingBuilder::add);
        BwtBlocks.cornerBlocks.stream().filter(Predicate.not(MaterialInheritedBlock::isWood)).forEach(cornerBuilder::add);
        BwtBlocks.columnBlocks.stream().filter(Predicate.not(MaterialInheritedBlock::isWood)).forEach(columnBuilder::add);
        BwtBlocks.pedestalBlocks.stream().filter(Predicate.not(MaterialInheritedBlock::isWood)).forEach(pedestalBuilder::add);
        BwtBlocks.tableBlocks.stream().filter(Predicate.not(MaterialInheritedBlock::isWood)).forEach(tableBuilder::add);
    }

    private void addVases() {
        FabricTagBuilder vasesBuilder = getOrCreateTagBuilder(BwtBlockTags.VASES);
        DyeUtils.streamColorItemsSorted(BwtBlocks.vaseBlocks).forEach(vasesBuilder::add);
    }

    private void addWoolSlabs() {
        FabricTagBuilder woolSlabsBuilder = getOrCreateTagBuilder(BwtBlockTags.WOOL_SLABS);
        DyeUtils.streamColorItemsSorted(BwtBlocks.woolSlabBlocks).forEach(woolSlabsBuilder::add);
        getOrCreateTagBuilder(BlockTags.SLABS).forceAddTag(BwtBlockTags.WOOL_SLABS);
    }

    protected void addSawTags() {
        getOrCreateTagBuilder(BwtBlockTags.SURVIVES_SAW_BLOCK)
                .add(BwtBlocks.COMPANION_SLAB.get())
                .add(Blocks.MELON_STEM)
                .add(Blocks.PUMPKIN_STEM)
                .add(Blocks.ATTACHED_MELON_STEM)
                .add(Blocks.ATTACHED_PUMPKIN_STEM)
                .add(Blocks.FROGSPAWN)
                .forceAddTag(BlockTags.FIRE)
                .forceAddTag(BlockTags.SAPLINGS);

        getOrCreateTagBuilder(BwtBlockTags.SAW_BREAKS_DROPS_LOOT)
                .forceAddTag(BlockTags.FLOWERS)
                .forceAddTag(BlockTags.LEAVES)
                .forceAddTag(BlockTags.WOODEN_DOORS)
                .forceAddTag(BlockTags.WOODEN_TRAPDOORS)
                .forceAddTag(BlockTags.WOODEN_BUTTONS)
                .forceAddTag(BlockTags.WOODEN_PRESSURE_PLATES)
                .forceAddTag(BlockTags.ALL_SIGNS)
                .forceAddTag(BlockTags.BANNERS)
                .forceAddTag(BlockTags.CANDLE_CAKES)
                .forceAddTag(BlockTags.CORAL_PLANTS)
                .forceAddTag(BlockTags.CORAL_PLANTS)
                .add(Blocks.BAMBOO)
                .add(Blocks.BARREL)
                .add(Blocks.BEEHIVE)
                .add(Blocks.BEETROOTS)
                .add(Blocks.BIG_DRIPLEAF)
                .add(Blocks.BIG_DRIPLEAF_STEM)
                .add(Blocks.BOOKSHELF)
                .add(Blocks.CACTUS)
                .add(Blocks.CAKE)
                .add(Blocks.CAMPFIRE)
                .add(Blocks.CARROTS)
                .add(Blocks.CARVED_PUMPKIN)
                .add(Blocks.CHEST)
                .add(Blocks.CHISELED_BOOKSHELF)
                .add(Blocks.CHORUS_PLANT)
                .add(Blocks.COBWEB)
                .add(Blocks.COCOA)
                .add(Blocks.COMPOSTER)
                .add(Blocks.CRAFTING_TABLE)
                .add(Blocks.CRIMSON_FUNGUS)
                .add(Blocks.CAVE_VINES)
                .add(Blocks.CAVE_VINES_PLANT)
                .add(Blocks.FERN)
                .add(Blocks.JACK_O_LANTERN)
                .add(Blocks.JUKEBOX)
                .add(Blocks.KELP)
                .add(Blocks.KELP_PLANT)
                .add(Blocks.LARGE_FERN)
                .add(Blocks.LECTERN)
                .add(Blocks.LILY_PAD)
                .add(Blocks.MANGROVE_ROOTS)
                .add(Blocks.MELON)
                .add(Blocks.POTATOES)
                .add(Blocks.PITCHER_CROP)
                .add(Blocks.PITCHER_PLANT)
                .add(Blocks.PUMPKIN)
                .add(Blocks.COMPARATOR)
                .add(Blocks.REPEATER)
                .add(Blocks.REDSTONE_TORCH)
                .add(Blocks.REDSTONE_WALL_TORCH)
                .add(Blocks.REDSTONE_WIRE)
                .add(Blocks.SEA_PICKLE)
                .add(Blocks.SEAGRASS)
                .add(Blocks.SHORT_GRASS)
                .add(Blocks.SMALL_DRIPLEAF)
                .add(Blocks.SOUL_CAMPFIRE)
                .add(Blocks.SOUL_TORCH)
                .add(Blocks.SOUL_WALL_TORCH)
                .add(Blocks.SPORE_BLOSSOM)
                .add(Blocks.SUGAR_CANE)
                .add(Blocks.TALL_GRASS)
                .add(Blocks.TALL_SEAGRASS)
                .add(Blocks.TORCH)
                .add(Blocks.TORCHFLOWER)
                .add(Blocks.TORCHFLOWER_CROP)
                .add(Blocks.TRAPPED_CHEST)
                .add(Blocks.TRIPWIRE)
                .add(Blocks.TURTLE_EGG)
                .add(Blocks.TWISTING_VINES)
                .add(Blocks.TWISTING_VINES_PLANT)
                .add(Blocks.WALL_TORCH)
                .add(Blocks.WARPED_FUNGUS)
                .add(Blocks.WEEPING_VINES)
                .add(Blocks.WEEPING_VINES_PLANT)
                .add(Blocks.WHEAT)
                .add(BwtBlocks.AXLE.get())
                .add(BwtBlocks.GEAR_BOX.get())
                .add(BwtBlocks.REDSTONE_CLUTCH.get())
                .add(BwtBlocks.SAW.get())
                .add(BwtBlocks.GRATE.get())
                .add(BwtBlocks.SLATS.get())
                .add(BwtBlocks.WICKER_PANE.get())
                .add(BwtBlocks.HEMP_CROP.get())
                .add(BwtBlocks.COMPANION_SLAB.get());
    }

    protected void addDirtSlabCompatibilityTags() {
        getOrCreateTagBuilder(BwtBlockTags.CAN_CONVERT_TO_PODZOL)
                .add(Blocks.DIRT)
                .add(Blocks.GRASS_BLOCK)
                .add(Blocks.COARSE_DIRT)
                .add(Blocks.MYCELIUM)
                .add(Blocks.ROOTED_DIRT)
                .add(Blocks.MOSS_BLOCK)
                .add(Blocks.MUD)
                .add(Blocks.MUDDY_MANGROVE_ROOTS);
        getOrCreateTagBuilder(BwtBlockTags.CAN_CONVERT_TO_PODZOL_SLAB)
                .add(BwtBlocks.DIRT_SLAB.get())
                .add(BwtBlocks.GRASS_SLAB.get())
                .add(BwtBlocks.MYCELIUM_SLAB.get());
    }

    protected void addModCompatibilityTags() {
        getOrCreateTagBuilder(CompatibilityTags.UNAFFECTED_BY_RICH_SOIL).add(BwtBlocks.HEMP_CROP.get());
    }
}
