package com.bwt.blocks.blood_wood;

import com.bwt.blocks.*;
import com.bwt.features.BwtConfiguredFeatures;
import com.bwt.utils.Id;
import net.minecraft.core.Direction;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.ArrayList;
import java.util.Optional;

public class BloodWoodBlocks {
    public static final BlockSetType BLOCK_SET_TYPE = BlockSetType.register(new BlockSetType(Id.of("blood_wood").toString()));
    public static final WoodType WOOD_TYPE = WoodType.register(new WoodType(Id.of("blood_wood").toString(), BLOCK_SET_TYPE));

    public static final DeferredBlock<Block> LOG = BwtBlocks.BLOCKS.register("blood_wood_log", () -> new BloodWoodLogBlock(BlockBehaviour.Properties.of()
            .mapColor(state -> state.getValue(BloodWoodLogBlock.AXIS) == Direction.Axis.Y ? MapColor.CRIMSON_HYPHAE : MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0f)
            .sound(SoundType.STEM)
            .ignitedByLava()
    ));
    public static final DeferredBlock<Block> STRIPPED_LOG = BwtBlocks.BLOCKS.register("stripped_blood_wood_log", () -> new RotatedPillarBlock(BlockBehaviour.Properties.of()
            .mapColor(state -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? MapColor.CRIMSON_HYPHAE : MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.0f)
            .sound(SoundType.STEM)
            .ignitedByLava()
    ));
    public static final DeferredBlock<Block> WOOD = BwtBlocks.BLOCKS.register("blood_wood_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_HYPHAE)));
    public static final DeferredBlock<Block> STRIPPED_WOOD = BwtBlocks.BLOCKS.register("stripped_blood_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_HYPHAE)));
    public static final DeferredBlock<Block> LEAVES = BwtBlocks.BLOCKS.register("blood_wood_leaves", () -> new BloodWoodLeavesBlock(
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.PLANT)
                    .strength(0.2F)
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating(Blocks::never)
                    .isViewBlocking(Blocks::never)
                    .ignitedByLava()
                    .pushReaction(PushReaction.DESTROY)
                    .isRedstoneConductor(Blocks::never)
    ));
    public static final DeferredBlock<Block> SAPLING = BwtBlocks.BLOCKS.register("blood_wood_sapling", () -> new BloodWoodSaplingBlock(
            new TreeGrower(
                    Id.of("blood_wood").toString(),
                    Optional.empty(),
                    Optional.of(BwtConfiguredFeatures.BLOOD_WOOD_KEY),
                    Optional.empty()
            ),
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SAPLING).mapColor(MapColor.COLOR_RED)
    ));
    public static final DeferredBlock<Block> POTTED_SAPLING = BwtBlocks.BLOCKS.register("potted_blood_wood_sapling", () -> new FlowerPotBlock(
            SAPLING.get(),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_OAK_SAPLING)
    ));
    public static final DeferredBlock<Block> PLANKS = BwtBlocks.BLOCKS.register("blood_wood_planks", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PLANKS)));
    public static final DeferredBlock<Block> BUTTON = BwtBlocks.BLOCKS.register("blood_wood_button", () -> new ButtonBlock(BLOCK_SET_TYPE, 30, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_BUTTON)));
    public static final DeferredBlock<Block> FENCE = BwtBlocks.BLOCKS.register("blood_wood_fence", () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_FENCE)));
    public static final DeferredBlock<Block> FENCE_GATE = BwtBlocks.BLOCKS.register("blood_wood_fence_gate", () -> new FenceGateBlock(WOOD_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_FENCE_GATE)));
    public static final DeferredBlock<Block> PRESSURE_PLATE = BwtBlocks.BLOCKS.register("blood_wood_pressure_plate", () -> new PressurePlateBlock(BLOCK_SET_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_PRESSURE_PLATE)));
    public static final DeferredBlock<Block> SLAB = BwtBlocks.BLOCKS.register("blood_wood_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_SLAB)));
    public static final DeferredBlock<Block> STAIRS = BwtBlocks.BLOCKS.register("blood_wood_stairs", () -> new StairBlock(PLANKS.get().defaultBlockState(), BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_STAIRS)));
    public static final DeferredBlock<Block> DOOR = BwtBlocks.BLOCKS.register("blood_wood_door", () -> new DoorBlock(BLOCK_SET_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_DOOR)));
    public static final DeferredBlock<Block> TRAPDOOR = BwtBlocks.BLOCKS.register("blood_wood_trapdoor", () -> new TrapDoorBlock(BLOCK_SET_TYPE, BlockBehaviour.Properties.ofFullCopy(Blocks.CRIMSON_TRAPDOOR)));

    public static final DeferredItem<BlockItem> LOG_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(LOG);
    public static final DeferredItem<BlockItem> STRIPPED_LOG_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(STRIPPED_LOG);
    public static final DeferredItem<BlockItem> WOOD_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(WOOD);
    public static final DeferredItem<BlockItem> STRIPPED_WOOD_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(STRIPPED_WOOD);
    public static final DeferredItem<BlockItem> LEAVES_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(LEAVES);
    public static final DeferredItem<BlockItem> SAPLING_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(SAPLING);
    public static final DeferredItem<BlockItem> PLANKS_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(PLANKS);
    public static final DeferredItem<BlockItem> BUTTON_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(BUTTON);
    public static final DeferredItem<BlockItem> FENCE_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(FENCE);
    public static final DeferredItem<BlockItem> FENCE_GATE_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(FENCE_GATE);
    public static final DeferredItem<BlockItem> PRESSURE_PLATE_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(PRESSURE_PLATE);
    public static final DeferredItem<BlockItem> SLAB_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(SLAB);
    public static final DeferredItem<BlockItem> STAIRS_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(STAIRS);
    public static final DeferredItem<BlockItem> DOOR_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(DOOR);
    public static final DeferredItem<BlockItem> TRAPDOOR_ITEM = BwtBlocks.BLOCK_ITEMS.registerSimpleBlockItem(TRAPDOOR);

    // Built after registration in commonSetup
    public static BlockFamily blockFamily;

    // Blood wood mini blocks, assigned after registration in commonSetup
    public static SidingBlock sidingBlock;
    public static MouldingBlock mouldingBlock;
    public static CornerBlock cornerBlock;
    public static PedestalBlock pedestalBlock;
    public static ColumnBlock columnBlock;
    public static TableBlock tableBlock;

    public static void commonSetup() {
        blockFamily = BlockFamilies.familyBuilder(PLANKS.get())
                .button(BUTTON.get())
                .fence(FENCE.get())
                .fenceGate(FENCE_GATE.get())
                .pressurePlate(PRESSURE_PLATE.get())
                .slab(SLAB.get())
                .stairs(STAIRS.get())
                .door(DOOR.get())
                .trapdoor(TRAPDOOR.get())
                .recipeGroupPrefix("wooden")
                .recipeUnlockedBy("has_planks")
                .getFamily();
    }

    public static void initializeMiniBlocks(
            ArrayList<SidingBlock> sidingBlocks,
            ArrayList<MouldingBlock> mouldingBlocks,
            ArrayList<CornerBlock> cornerBlocks,
            ArrayList<ColumnBlock> columnBlocks,
            ArrayList<PedestalBlock> pedestalBlocks,
            ArrayList<TableBlock> tableBlocks
    ) {
        sidingBlock = sidingBlocks.stream().filter(block -> block.fullBlock.equals(PLANKS.get())).findFirst().orElse(null);
        mouldingBlock = mouldingBlocks.stream().filter(block -> block.fullBlock.equals(PLANKS.get())).findFirst().orElse(null);
        cornerBlock = cornerBlocks.stream().filter(block -> block.fullBlock.equals(PLANKS.get())).findFirst().orElse(null);
        pedestalBlock = pedestalBlocks.stream().filter(block -> block.fullBlock.equals(PLANKS.get())).findFirst().orElse(null);
        columnBlock = columnBlocks.stream().filter(block -> block.fullBlock.equals(PLANKS.get())).findFirst().orElse(null);
        tableBlock = tableBlocks.stream().filter(block -> block.fullBlock.equals(PLANKS.get())).findFirst().orElse(null);
    }
}
