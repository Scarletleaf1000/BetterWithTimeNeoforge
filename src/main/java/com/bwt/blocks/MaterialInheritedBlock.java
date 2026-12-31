package com.bwt.blocks;

import com.bwt.blocks.blood_wood.BloodWoodBlocks;
import com.bwt.utils.Id;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.neoforged.neoforge.registries.DeferredRegister;

public abstract class MaterialInheritedBlock extends Block {
    public final Block fullBlock;
    public boolean isWood = false;

    public MaterialInheritedBlock(Properties settings, Block fullBlock) {
        super(settings);
        this.fullBlock = fullBlock;
    }

    public boolean isWood() {
        return isWood;
    }

    public static void registerMaterialBlocks(
            DeferredRegister.Blocks blocks,
            DeferredRegister.Items items,
            ArrayList<SidingBlock> sidingBlocks,
            ArrayList<MouldingBlock> mouldingBlocks,
            ArrayList<CornerBlock> cornerBlocks,
            ArrayList<ColumnBlock> columnBlocks,
            ArrayList<PedestalBlock> pedestalBlocks,
            ArrayList<TableBlock> tableBlocks
    ) {
        record MiniBlockTarget(Supplier<Block> fullBlock, String baseName, boolean isWood) {}

        List<MiniBlockTarget> targets = new ArrayList<>();

        Stream.concat(
                WoodType.values()
                        .map(woodType -> woodType.name().contains(":")
                                ? ResourceLocation.parse(woodType.name() + "_planks")
                                : Id.mc(woodType.name() + "_planks"))
                        .map(BuiltInRegistries.BLOCK::getOptional)
                        .filter(Optional::isPresent)
                        .map(Optional::get),
                Stream.of(Blocks.BAMBOO_MOSAIC)
        ).forEach(block -> targets.add(new MiniBlockTarget(
                () -> block,
                BuiltInRegistries.BLOCK.getKey(block).getPath(),
                true
        )));
        // Blood wood planks are not yet in the vanilla registry when this runs, so the
        // supplier and id are resolved lazily at registration time.
        targets.add(new MiniBlockTarget(BloodWoodBlocks.PLANKS::get, "blood_wood_planks", true));

        List<BlockFamily> blockFamilies = List.of(
                BlockFamilies.COBBLESTONE,
                BlockFamilies.STONE,
                BlockFamilies.STONE_BRICK,
                BlockFamilies.MOSSY_STONE_BRICKS,
                BlockFamilies.SANDSTONE,
                BlockFamilies.RED_SANDSTONE,
                BlockFamilies.BRICKS,
                BlockFamilies.NETHER_BRICKS,
                BlockFamilies.DIORITE,
                BlockFamilies.POLISHED_DIORITE,
                BlockFamilies.ANDESITE,
                BlockFamilies.POLISHED_ANDESITE,
                BlockFamilies.GRANITE,
                BlockFamilies.POLISHED_GRANITE,
                BlockFamilies.COBBLED_DEEPSLATE,
                BlockFamilies.TUFF,
                BlockFamilies.MUD_BRICKS,
                BlockFamilies.PRISMARINE,
                BlockFamilies.END_STONE_BRICKS,
                BlockFamilies.PURPUR
        );
        blockFamilies.stream().map(BlockFamily::getBaseBlock).forEach(block -> targets.add(new MiniBlockTarget(
                () -> block,
                BuiltInRegistries.BLOCK.getKey(block).getPath(),
                false
        )));

        for (MiniBlockTarget target : targets) {
            Supplier<Block> fullBlock = target.fullBlock();
            boolean isWood = target.isWood();
            String baseName = target.baseName();

            var siding = blocks.register(baseName + "_siding", () -> {
                SidingBlock block = isWood ? SidingBlock.ofWoodBlock(fullBlock.get()) : SidingBlock.ofBlock(fullBlock.get());
                sidingBlocks.add(block);
                return block;
            });
            var moulding = blocks.register(baseName + "_moulding", () -> {
                MouldingBlock block = isWood ? MouldingBlock.ofWoodBlock(fullBlock.get()) : MouldingBlock.ofBlock(fullBlock.get());
                mouldingBlocks.add(block);
                return block;
            });
            var corner = blocks.register(baseName + "_corner", () -> {
                CornerBlock block = isWood ? CornerBlock.ofWoodBlock(fullBlock.get()) : CornerBlock.ofBlock(fullBlock.get());
                cornerBlocks.add(block);
                return block;
            });
            var column = blocks.register(baseName + "_column", () -> {
                ColumnBlock block = isWood ? ColumnBlock.ofWoodBlock(fullBlock.get()) : ColumnBlock.ofBlock(fullBlock.get());
                columnBlocks.add(block);
                return block;
            });
            var pedestal = blocks.register(baseName + "_pedestal", () -> {
                PedestalBlock block = isWood ? PedestalBlock.ofWoodBlock(fullBlock.get()) : PedestalBlock.ofBlock(fullBlock.get());
                pedestalBlocks.add(block);
                return block;
            });
            var table = blocks.register(baseName + "_table", () -> {
                TableBlock block = isWood ? TableBlock.ofWoodBlock(fullBlock.get()) : TableBlock.ofBlock(fullBlock.get());
                tableBlocks.add(block);
                return block;
            });
            items.registerSimpleBlockItem(siding);
            items.registerSimpleBlockItem(moulding);
            items.registerSimpleBlockItem(corner);
            items.registerSimpleBlockItem(column);
            items.registerSimpleBlockItem(pedestal);
            items.registerSimpleBlockItem(table);
        }
    }
}
