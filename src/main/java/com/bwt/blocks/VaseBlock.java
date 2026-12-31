package com.bwt.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import java.util.Arrays;
import java.util.HashMap;

public class VaseBlock extends Block {
    public static final VoxelShape outlineShape = Block.box(3, 0, 3, 13, 16, 13);

    protected final DyeColor dyeColor;
    public VaseBlock(DyeColor color, Properties settings) {
        super(settings);
        this.dyeColor = color;
    }

    public static void registerColors(DeferredRegister.Blocks blocks, DeferredRegister.Items items, HashMap<DyeColor, VaseBlock> vaseBlocks) {
        Arrays.stream(DyeColor.values()).forEach(dyeColor -> {
            var vase = blocks.register("vase_" + dyeColor.getName(), () -> {
                VaseBlock vaseBlock = new VaseBlock(dyeColor, Properties.of()
                        .noOcclusion()
                        .isRedstoneConductor((state, level, pos) -> false)
                        .sound(SoundType.GLASS)
                        .destroyTime(0f)
                );
                vaseBlocks.put(dyeColor, vaseBlock);
                return vaseBlock;
            });
            items.registerSimpleBlockItem(vase);
        });
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return outlineShape;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return outlineShape;
    }
}
