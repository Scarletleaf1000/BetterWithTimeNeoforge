package com.bwt.generation;

import com.bwt.blocks.*;
import com.bwt.blocks.abstract_cooking_pot.AbstractCookingPotBlock;
import com.bwt.blocks.dirt_slab.DirtSlabBlock;
import com.bwt.blocks.lens.LensBeamBlock;
import com.bwt.blocks.turntable.TurntableBlock;
import com.bwt.blocks.unfired_pottery.UnfiredPotteryBlock;
import com.bwt.items.BwtItems;
import com.bwt.utils.DyeUtils;
import com.bwt.utils.Id;
import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.core.Direction;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.Condition;
import net.minecraft.data.models.blockstates.MultiPartGenerator;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplate;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import java.util.List;
import java.util.Optional;

public class ModelGenerator extends FabricModelProvider {
    public ModelGenerator(FabricDataOutput generator) {
        super(generator);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        generateDirtAndGrassSlab(blockStateModelGenerator);
        generateCompanionBlocks(blockStateModelGenerator);
        generateBloodWoodBlocks(blockStateModelGenerator);
        generateStokedFireBlock(blockStateModelGenerator);
        blockStateModelGenerator.delegateItemModel(BwtBlocks.SAW.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SAW.get()));
        BwtBlocks.sidingBlocks.forEach(sidingBlock -> generateSidingBlock(blockStateModelGenerator, sidingBlock));
        BwtBlocks.mouldingBlocks.forEach(mouldingBlock -> generateMouldingBlock(blockStateModelGenerator, mouldingBlock));
        BwtBlocks.cornerBlocks.forEach(cornerBlock -> generateCornerBlock(blockStateModelGenerator, cornerBlock));
        BwtBlocks.columnBlocks.forEach(columnBlock -> generateColumnBlock(blockStateModelGenerator, columnBlock));
        BwtBlocks.pedestalBlocks.forEach(pedestalBlock -> generatePedestalBlock(blockStateModelGenerator, pedestalBlock));
        BwtBlocks.tableBlocks.forEach(tableBlock -> generateTableBlock(blockStateModelGenerator, tableBlock));
        BwtBlocks.vaseBlocks.values().forEach(vaseBlock -> generateVaseBlock(blockStateModelGenerator, vaseBlock));
        BwtBlocks.woolSlabBlocks.forEach((dyeColor, woolSlab) -> generateWoolSlab(blockStateModelGenerator, dyeColor, woolSlab));
        blockStateModelGenerator.createActiveRail(BwtBlocks.STONE_DETECTOR_RAIL.get());
        blockStateModelGenerator.createActiveRail(BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get());
        blockStateModelGenerator.createSimpleFlatItemModel(BwtBlocks.SLATS.get());
        blockStateModelGenerator.createSimpleFlatItemModel(BwtBlocks.GRATE.get());
        blockStateModelGenerator.createSimpleFlatItemModel(BwtBlocks.WICKER_PANE.get());
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.CAULDRON.get(),
                        Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.CAULDRON.get()))
                ).with(PropertyDispatch.property(AbstractCookingPotBlock.TIP_DIRECTION)
                        .select(Direction.UP, Variant.variant())
                        .select(Direction.NORTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.SOUTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.WEST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.EAST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R270).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                )
        );
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.CRUCIBLE.get(),
                        Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.CRUCIBLE.get()))
                ).with(PropertyDispatch.property(AbstractCookingPotBlock.TIP_DIRECTION)
                        .select(Direction.UP, Variant.variant())
                        .select(Direction.NORTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.SOUTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.WEST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.EAST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R270).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                )
        );
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.PULLEY.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelTemplates.CUBE_BOTTOM_TOP.create(
                                        BwtBlocks.PULLEY.get(),
                                        TexturedModel.CUBE_TOP_BOTTOM.get(BwtBlocks.PULLEY.get()).getMapping().put(TextureSlot.TOP, TextureMapping.getBlockTexture(BwtBlocks.PULLEY.get(), "_side")),
                                        blockStateModelGenerator.modelOutput
                                )
                        )
                )
        );
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(BwtBlocks.TURNTABLE.get())
                .with(PropertyDispatch.property(TurntableBlock.TICK_SETTING)
                        .select(0, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.TURNTABLE.get(), "_0")))
                        .select(1, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.TURNTABLE.get(), "_1")))
                        .select(2, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.TURNTABLE.get(), "_2")))
                        .select(3, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.TURNTABLE.get(), "_3")))
                )
        );
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.PLATFORM.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelLocationUtils.getModelLocation(BwtBlocks.PLATFORM.get())
                        )
                )
        );
        ResourceLocation bellowsId = ModelLocationUtils.getModelLocation(BwtBlocks.BELLOWS.get());
        ResourceLocation bellowsCompressedId = bellowsId.withSuffix("_compressed");
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(BwtBlocks.BELLOWS.get())
                .with(PropertyDispatch.property(BellowsBlock.MECH_POWERED)
                        .select(true, Variant.variant().with(VariantProperties.MODEL, bellowsCompressedId))
                        .select(false, Variant.variant().with(VariantProperties.MODEL, bellowsId))
                )
                .with(BlockModelGenerators.createHorizontalFacingDispatch())
        );
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.SOUL_FORGE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SOUL_FORGE.get()))
                .with(BlockModelGenerators.createHorizontalFacingDispatch())
        );
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.SCREW_PUMP.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SCREW_PUMP.get()))
                .with(BlockModelGenerators.createHorizontalFacingDispatch())
        );

        blockStateModelGenerator.skipAutoItemBlock(BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get());
        for (UnfiredPotteryBlock unfiredPotteryBlock : new UnfiredPotteryBlock[]{BwtBlocks.UNFIRED_DECORATED_POT.get(), BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get(), BwtBlocks.UNFIRED_CRUCIBLE.get(), BwtBlocks.UNFIRED_PLANTER.get(), BwtBlocks.UNFIRED_VASE.get(), BwtBlocks.UNFIRED_URN.get(), BwtBlocks.UNFIRED_FLOWER_POT.get()}) {
            blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(unfiredPotteryBlock)
                    .with(PropertyDispatch.property(UnfiredPotteryBlock.COOKING)
                            .select(false, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(unfiredPotteryBlock)))
                            .select(true, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(unfiredPotteryBlock).withSuffix("_cooking")))
                    )
            );
        }
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(BwtBlocks.URN.get())
                .with(PropertyDispatch.property(UrnBlock.CONNECTED_UP)
                        .select(false, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.URN.get())))
                        .select(true, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.URN.get()).withSuffix("_connected_up")))
                )
        );
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.PLANTER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.PLANTER.get())));
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.SOIL_PLANTER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SOIL_PLANTER.get())));
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.SOUL_SAND_PLANTER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SOUL_SAND_PLANTER.get())));
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.GRASS_PLANTER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.GRASS_PLANTER.get())));
        ResourceLocation buddyBlockModelId = TexturedModel.createDefault(block -> TextureMapping.orientableCubeOnlyTop(block).put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_side")), ModelTemplates.CUBE_ORIENTABLE)
                .create(BwtBlocks.BUDDY.get(), blockStateModelGenerator.modelOutput);
        ResourceLocation buddyBlockPoweredModelId = TexturedModel.createDefault(block -> new TextureMapping().put(TextureSlot.SIDE, TextureMapping.getBlockTexture(block, "_side_powered")).put(TextureSlot.FRONT, TextureMapping.getBlockTexture(block, "_front_powered")).put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_side_powered")), ModelTemplates.CUBE_ORIENTABLE)
                .createWithSuffix(BwtBlocks.BUDDY.get(), "_powered", blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.BUDDY.get(), Variant.variant().with(VariantProperties.MODEL, buddyBlockModelId))
                        .with(BlockModelGenerators.createBooleanModelDispatch(BuddyBlock.POWERED, buddyBlockPoweredModelId, buddyBlockModelId))
                        .with(BlockModelGenerators.createFacingDispatch())
        );
        TexturedModel.createDefault(block -> TextureMapping.orientableCubeOnlyTop(block).put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_side")), ModelTemplates.CUBE_ORIENTABLE)
                .create(BwtBlocks.SOAP.get(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.delegateItemModel(BwtBlocks.SOAP.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SOAP.get()));
        blockStateModelGenerator.createTrivialBlock(BwtBlocks.ROPE_COIL.get(), TexturedModel.COLUMN);
        blockStateModelGenerator.createTrivialBlock(BwtBlocks.PADDING.get(), TexturedModel.CUBE);
        blockStateModelGenerator.createTrivialBlock(BwtBlocks.WICKER.get(), TexturedModel.CUBE);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createRotatedVariant(BwtBlocks.DUNG.get(), ModelLocationUtils.getModelLocation(BwtBlocks.DUNG.get())));
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(
                BwtBlocks.WICKER_SLAB.get(),
                ModelLocationUtils.getModelLocation(BwtBlocks.WICKER_SLAB.get()),
                ModelLocationUtils.getModelLocation(BwtBlocks.WICKER_SLAB.get(), "_top"),
                ModelLocationUtils.getModelLocation(BwtBlocks.WICKER.get())
        ));
        generateMiningChargeBlock(blockStateModelGenerator);
        TexturedModel.createDefault(TextureMapping::commandBlock, ModelTemplates.COMMAND_BLOCK)
                .create(BwtBlocks.LENS.get(), blockStateModelGenerator.modelOutput);
        generateDebugLensBeam(blockStateModelGenerator);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BwtBlocks.LENS_BEAM_GLASS.get(), ModelLocationUtils.getModelLocation(Blocks.GLASS)));
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.AQUEDUCT.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelTemplates.CUBE_BOTTOM_TOP.create(
                                        BwtBlocks.AQUEDUCT.get(),
                                        TexturedModel.CUBE_TOP_BOTTOM.get(BwtBlocks.AQUEDUCT.get()).getMapping(),
                                        blockStateModelGenerator.modelOutput
                                )
                        )
                )
        );

        blockStateModelGenerator.delegateItemModel(BwtBlocks.AQUEDUCT.get(), ModelLocationUtils.getModelLocation(BwtBlocks.AQUEDUCT.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.ANCHOR.get(), ModelLocationUtils.getModelLocation(BwtBlocks.ANCHOR.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.AXLE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.AXLE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.CREATIVE_POWER_SOURCE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.CREATIVE_POWER_SOURCE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.BLOCK_DISPENSER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.BLOCK_DISPENSER.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.CAULDRON.get(), ModelLocationUtils.getModelLocation(BwtBlocks.CAULDRON.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.CRUCIBLE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.CRUCIBLE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.DETECTOR.get(), ModelLocationUtils.getModelLocation(BwtBlocks.DETECTOR.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.GEAR_BOX.get(), ModelLocationUtils.getModelLocation(BwtBlocks.GEAR_BOX.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.SCREW_PUMP.get(), ModelLocationUtils.getModelLocation(BwtBlocks.SCREW_PUMP.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.REDSTONE_CLUTCH.get(), ModelLocationUtils.getModelLocation(BwtBlocks.REDSTONE_CLUTCH.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.HAND_CRANK.get(), ModelLocationUtils.getModelLocation(BwtBlocks.HAND_CRANK.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.HIBACHI.get(), ModelLocationUtils.getModelLocation(BwtBlocks.HIBACHI.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.HOPPER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.HOPPER.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.LENS.get(), ModelLocationUtils.getModelLocation(BwtBlocks.LENS.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.LIGHT_BLOCK.get(), ModelLocationUtils.getModelLocation(BwtBlocks.LIGHT_BLOCK.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.MILL_STONE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.MILL_STONE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.PULLEY.get(), ModelLocationUtils.getModelLocation(BwtBlocks.PULLEY.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.TURNTABLE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.TURNTABLE.get(), "_0"));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.BELLOWS.get(), ModelLocationUtils.getModelLocation(BwtBlocks.BELLOWS.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.UNFIRED_DECORATED_POT.get(), ModelLocationUtils.getModelLocation(BwtBlocks.UNFIRED_DECORATED_POT.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.UNFIRED_CRUCIBLE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.UNFIRED_CRUCIBLE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.UNFIRED_PLANTER.get(), ModelLocationUtils.getModelLocation(BwtBlocks.UNFIRED_PLANTER.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.UNFIRED_VASE.get(), ModelLocationUtils.getModelLocation(BwtBlocks.UNFIRED_VASE.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.UNFIRED_URN.get(), ModelLocationUtils.getModelLocation(BwtBlocks.UNFIRED_URN.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.UNFIRED_FLOWER_POT.get(), ModelLocationUtils.getModelLocation(BwtBlocks.UNFIRED_FLOWER_POT.get()));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.VINE_TRAP.get(), ModelLocationUtils.getModelLocation(BwtBlocks.VINE_TRAP.get()));
        blockStateModelGenerator.createSimpleFlatItemModel(BwtBlocks.URN.get().asItem());
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(BwtItems.ARMOR_PLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.BELT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.BREEDING_HARNESS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.BROADHEAD.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.BROADHEAD_ARROW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.CANVAS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.COAL_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.CONCENTRATED_HELLFIRE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.CEMENT_BUCKET.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.COOKED_WOLF_CHOP.get(), Items.COOKED_PORKCHOP, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.DONUT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.DUNG.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.DYNAMITE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.FABRIC.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.FILAMENT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.FLOUR.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.FOUL_FOOD.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.FRIED_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.GEAR.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.GROUND_NETHERRACK.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.GLUE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.HAFT.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.HEMP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.HEMP_FIBER.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.HEMP_SEEDS.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.HELLFIRE_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.KIBBLE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.NETHERCOAL.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.PADDING.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.POACHED_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.POTASH.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.RAW_EGG.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.REDSTONE_EYE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.NETHERITE_MATTOCK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.NETHERITE_BATTLE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.ROPE.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.ROTTED_ARROW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SAW_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SAIL.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SCOURED_LEATHER.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SCREW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SOAP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SOUL_DUST.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.SOUL_URN.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.STRAP.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.TALLOW.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.TANNED_LEATHER.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.WATER_WHEEL.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.WINDMILL.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.WOLF_CHOP.get(), Items.PORKCHOP, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(BwtItems.WOOD_BLADE.get(), ModelTemplates.FLAT_ITEM);
    }

    private void generateBloodWoodBlocks(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.woodProvider(BloodWoodBlocks.LOG.get()).logWithHorizontal(BloodWoodBlocks.LOG.get()).wood(BloodWoodBlocks.WOOD.get());
        blockStateModelGenerator.woodProvider(BloodWoodBlocks.STRIPPED_LOG.get()).logWithHorizontal(BloodWoodBlocks.STRIPPED_LOG.get()).wood(BloodWoodBlocks.STRIPPED_WOOD.get());
        blockStateModelGenerator.createTrivialBlock(BloodWoodBlocks.LEAVES.get(), TexturedModel.LEAVES);
        blockStateModelGenerator.createPlant(BloodWoodBlocks.SAPLING.get(), BloodWoodBlocks.POTTED_SAPLING.get(), BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.family(BloodWoodBlocks.blockFamily.getBaseBlock()).generateFor(BloodWoodBlocks.blockFamily);
    }

    private void generateCompanionBlocks(BlockModelGenerators blockStateModelGenerator) {
        ResourceLocation companionCubeModelId = TexturedModel.ORIENTABLE_ONLY_TOP.create(BwtBlocks.COMPANION_CUBE.get(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.COMPANION_CUBE.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelLocationUtils.getModelLocation(BwtBlocks.COMPANION_CUBE.get())
                        )
                ).with(BlockModelGenerators.createFacingDispatch())
        );
        ResourceLocation companionSlabBottom = TexturedModel.createDefault(
                block -> new TextureMapping()
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(BwtBlocks.COMPANION_CUBE.get(), "_top"))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(BwtBlocks.COMPANION_SLAB.get(), "_top"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(BwtBlocks.COMPANION_CUBE.get(), "_side"))
                , ModelTemplates.SLAB_BOTTOM
        ).create(BwtBlocks.COMPANION_SLAB.get(), blockStateModelGenerator.modelOutput);
        ResourceLocation companionSlabTop = TexturedModel.createDefault(
                block -> new TextureMapping()
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(BwtBlocks.COMPANION_SLAB.get(), "_top"))
                        .put(TextureSlot.TOP, TextureMapping.getBlockTexture(BwtBlocks.COMPANION_CUBE.get(), "_top"))
                        .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(BwtBlocks.COMPANION_CUBE.get(), "_side"))
                , ModelTemplates.SLAB_TOP
        ).create(BwtBlocks.COMPANION_SLAB.get(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(BwtBlocks.COMPANION_SLAB.get(), companionSlabBottom, companionSlabTop, companionCubeModelId));
        blockStateModelGenerator.delegateItemModel(BwtBlocks.COMPANION_SLAB.get(), companionSlabBottom);
    }

    private void generateStokedFireBlock(BlockModelGenerators blockStateModelGenerator) {
        ModelTemplate tallFireFloorTemplate = new ModelTemplate(Optional.of(Id.of("block/template_tall_fire_floor")), Optional.empty(), TextureSlot.FIRE);
        ModelTemplate shortFireFloorTemplate = new ModelTemplate(Optional.of(Id.of("block/template_short_fire_floor")), Optional.empty(), TextureSlot.FIRE);
        ModelTemplate tallFireSideTemplate = new ModelTemplate(Optional.of(Id.of("block/template_tall_fire_side")), Optional.empty(), TextureSlot.FIRE);
        ModelTemplate shortFireSideTemplate = new ModelTemplate(Optional.of(Id.of("block/template_short_fire_side")), Optional.empty(), TextureSlot.FIRE);
        ModelTemplate tallFireSideAltTemplate = new ModelTemplate(Optional.of(Id.of("block/template_tall_fire_side_alt")), Optional.empty(), TextureSlot.FIRE);
        ModelTemplate shortFireSideAltTemplate = new ModelTemplate(Optional.of(Id.of("block/template_short_fire_side_alt")), Optional.empty(), TextureSlot.FIRE);
        TextureMapping short0 = new TextureMapping().put(TextureSlot.FIRE, TextureMapping.getBlockTexture(BwtBlocks.STOKED_FIRE.get(), "_short_0"));
        TextureMapping short1 = new TextureMapping().put(TextureSlot.FIRE, TextureMapping.getBlockTexture(BwtBlocks.STOKED_FIRE.get(), "_short_1"));
        List<ResourceLocation> tallFloorIdentifiers = ImmutableList.of(
                tallFireFloorTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_tall_floor0"), TextureMapping.fire0(BwtBlocks.STOKED_FIRE.get()), blockStateModelGenerator.modelOutput),
                tallFireFloorTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_tall_floor1"), TextureMapping.fire1(BwtBlocks.STOKED_FIRE.get()), blockStateModelGenerator.modelOutput)
        );
        List<ResourceLocation> shortFloorIdentifiers = ImmutableList.of(
                tallFireFloorTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_short_floor0"), short0, blockStateModelGenerator.modelOutput),
                tallFireFloorTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_short_floor1"), short1, blockStateModelGenerator.modelOutput)
        );
        List<ResourceLocation> tallSideIdentifiers = ImmutableList.of(
                tallFireSideTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_tall_side0"), TextureMapping.fire0(BwtBlocks.STOKED_FIRE.get()), blockStateModelGenerator.modelOutput),
                tallFireSideTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_tall_side1"), TextureMapping.fire1(BwtBlocks.STOKED_FIRE.get()), blockStateModelGenerator.modelOutput),
                tallFireSideAltTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_tall_side_alt0"), TextureMapping.fire0(BwtBlocks.STOKED_FIRE.get()), blockStateModelGenerator.modelOutput),
                tallFireSideAltTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_tall_side_alt1"), TextureMapping.fire1(BwtBlocks.STOKED_FIRE.get()), blockStateModelGenerator.modelOutput)
        );
        List<ResourceLocation> shortSideIdentifiers = ImmutableList.of(
                tallFireSideTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_short_side0"), short0, blockStateModelGenerator.modelOutput),
                tallFireSideTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_short_side1"), short1, blockStateModelGenerator.modelOutput),
                tallFireSideAltTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_short_side_alt0"), short0, blockStateModelGenerator.modelOutput),
                tallFireSideAltTemplate.create(ModelLocationUtils.getModelLocation(BwtBlocks.STOKED_FIRE.get(), "_short_side_alt1"), short1, blockStateModelGenerator.modelOutput)
        );
        Condition whenShort = Condition.condition().term(StokedFireBlock.TWO_HIGH, false);
        Condition whenTall = Condition.condition().term(StokedFireBlock.TWO_HIGH, true);
        blockStateModelGenerator.blockStateOutput.accept(MultiPartGenerator.multiPart(BwtBlocks.STOKED_FIRE.get())
                .with(whenShort, BlockModelGenerators.wrapModels(shortFloorIdentifiers, blockStateVariant -> blockStateVariant))
                .with(whenTall, BlockModelGenerators.wrapModels(tallFloorIdentifiers, blockStateVariant -> blockStateVariant))
                .with(whenShort, BlockModelGenerators.wrapModels(shortSideIdentifiers, blockStateVariant -> blockStateVariant))
                .with(whenTall, BlockModelGenerators.wrapModels(tallSideIdentifiers, blockStateVariant -> blockStateVariant))
                .with(whenShort, BlockModelGenerators.wrapModels(shortSideIdentifiers, blockStateVariant -> blockStateVariant.with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)))
                .with(whenTall, BlockModelGenerators.wrapModels(tallSideIdentifiers, blockStateVariant -> blockStateVariant.with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)))
                .with(whenShort, BlockModelGenerators.wrapModels(shortSideIdentifiers, blockStateVariant -> blockStateVariant.with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)))
                .with(whenTall, BlockModelGenerators.wrapModels(tallSideIdentifiers, blockStateVariant -> blockStateVariant.with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)))
                .with(whenShort, BlockModelGenerators.wrapModels(shortSideIdentifiers, blockStateVariant -> blockStateVariant.with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)))
                .with(whenTall, BlockModelGenerators.wrapModels(tallSideIdentifiers, blockStateVariant -> blockStateVariant.with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))));
    }

    private void generateMiningChargeBlock(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.MINING_CHARGE.get(), Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.MINING_CHARGE.get())))
                        .with(PropertyDispatch
                                .properties(BlockStateProperties.ATTACH_FACE, BlockStateProperties.HORIZONTAL_FACING)
                                .select(AttachFace.CEILING, Direction.NORTH, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.CEILING, Direction.EAST, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                                .select(AttachFace.CEILING, Direction.SOUTH, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.CEILING, Direction.WEST, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.FLOOR, Direction.NORTH, Variant.variant())
                                .select(AttachFace.FLOOR, Direction.EAST, Variant.variant()
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.FLOOR, Direction.SOUTH, Variant.variant()
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.FLOOR, Direction.WEST, Variant.variant()
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                                .select(AttachFace.WALL, Direction.NORTH, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.WALL, Direction.EAST, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.WALL, Direction.SOUTH, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.WALL, Direction.WEST, Variant.variant()
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        )
        );
    }

    public static void generateDebugLensBeam(BlockModelGenerators blockStateModelGenerator) {
        LensBeamBlock beam = BwtBlocks.LENS_BEAM.get();
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(beam);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiPartGenerator
                        .multiPart(beam)
                        .with(
                                Condition.condition().term(LensBeamBlock.NORTH, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier)
                        ).with(
                                Condition.condition().term(LensBeamBlock.EAST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(LensBeamBlock.SOUTH, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
                        ).with(
                                Condition.condition().term(LensBeamBlock.WEST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
                        ).with(
                                Condition.condition().term(LensBeamBlock.DOWN, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(LensBeamBlock.UP, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                        )
        );
    }

    public static void generateScrewPump(BlockModelGenerators blockStateModelGenerator) {
        ScrewPumpBlock screwPump = BwtBlocks.SCREW_PUMP.get();
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(screwPump);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiPartGenerator
                        .multiPart(screwPump)
                        .with(
                                Condition.condition().term(LensBeamBlock.NORTH, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier)
                        ).with(
                                Condition.condition().term(LensBeamBlock.EAST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(LensBeamBlock.SOUTH, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180)
                        ).with(
                                Condition.condition().term(LensBeamBlock.WEST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)
                        ).with(
                                Condition.condition().term(LensBeamBlock.DOWN, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(LensBeamBlock.UP, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier).with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                        )
        );
    }

    public static void generatePaneBlock(BlockModelGenerators blockStateModelGenerator, Block pane) {
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(pane, "_post_ends");
        ResourceLocation identifier2 = ModelLocationUtils.getModelLocation(pane, "_post");
        ResourceLocation identifier3 = ModelLocationUtils.getModelLocation(pane, "_cap");
        ResourceLocation identifier4 = ModelLocationUtils.getModelLocation(pane, "_cap_alt");
        ResourceLocation identifier5 = ModelLocationUtils.getModelLocation(pane, "_side");
        ResourceLocation identifier6 = ModelLocationUtils.getModelLocation(pane, "_side_alt");
        blockStateModelGenerator.blockStateOutput.accept(
                MultiPartGenerator
                        .multiPart(pane)
                        .with(Variant.variant().with(VariantProperties.MODEL, identifier))
                        .with(
                                Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false),
                                Variant.variant().with(VariantProperties.MODEL, identifier2)
                        ).with(
                                Condition.condition().term(BlockStateProperties.NORTH, true).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false),
                                Variant.variant().with(VariantProperties.MODEL, identifier3)
                        ).with(
                                Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, true).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, false),
                                Variant.variant().with(VariantProperties.MODEL, identifier3).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, true).term(BlockStateProperties.WEST, false),
                                Variant.variant().with(VariantProperties.MODEL, identifier4)
                        ).with(
                                Condition.condition().term(BlockStateProperties.NORTH, false).term(BlockStateProperties.EAST, false).term(BlockStateProperties.SOUTH, false).term(BlockStateProperties.WEST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier4).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(BlockStateProperties.NORTH, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier5)
                        ).with(
                                Condition.condition().term(BlockStateProperties.EAST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier5).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                        ).with(
                                Condition.condition().term(BlockStateProperties.SOUTH, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier6)
                        ).with(
                                Condition.condition().term(BlockStateProperties.WEST, true),
                                Variant.variant().with(VariantProperties.MODEL, identifier6).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90)
                        )
        );
        blockStateModelGenerator.createSimpleFlatItemModel(pane);
    }

    public static void generateSidingBlock(BlockModelGenerators blockStateModelGenerator, SidingBlock sidingBlock) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(sidingBlock.fullBlock);
        ModelTemplate model = new ModelTemplate(Optional.of(Id.of("block/siding")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        model.create(sidingBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        sidingBlock,
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelLocationUtils.getModelLocation(sidingBlock)
                        ).with(VariantProperties.UV_LOCK, true)
                ).with(BlockModelGenerators.createFacingDispatch())
        );
        blockStateModelGenerator.delegateItemModel(sidingBlock, ModelLocationUtils.getModelLocation(sidingBlock));
    }

    public static void generateMouldingBlock(BlockModelGenerators blockStateModelGenerator, MouldingBlock mouldingBlock) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(mouldingBlock.fullBlock);
        ModelTemplate horizontalModel = new ModelTemplate(Optional.of(Id.of("block/moulding")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        ModelTemplate verticalModel = new ModelTemplate(Optional.of(Id.of("block/moulding_vertical")), Optional.of("_vertical"), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        ResourceLocation horizontalId = horizontalModel.create(mouldingBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation verticalId = verticalModel.create(mouldingBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(mouldingBlock).with(createMouldingOrientationMap(horizontalId, verticalId)));
        blockStateModelGenerator.delegateItemModel(mouldingBlock, horizontalId);
    }

    public static void generateCornerBlock(BlockModelGenerators blockStateModelGenerator, CornerBlock cornerBlock) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(cornerBlock.fullBlock);
        ModelTemplate model = new ModelTemplate(Optional.of(Id.of("block/corner")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        model.create(cornerBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        cornerBlock,
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelLocationUtils.getModelLocation(cornerBlock)
                        ).with(VariantProperties.UV_LOCK, true)
                ).with(createCornerOrientationMap())
        );
        blockStateModelGenerator.delegateItemModel(cornerBlock, ModelLocationUtils.getModelLocation(cornerBlock));
    }

    public static void generateColumnBlock(BlockModelGenerators blockStateModelGenerator, ColumnBlock columnBlock) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(columnBlock.fullBlock);
        ModelTemplate model = new ModelTemplate(Optional.of(Id.of("block/column")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        model.create(columnBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(columnBlock, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(columnBlock)).with(VariantProperties.UV_LOCK, true)));
        blockStateModelGenerator.delegateItemModel(columnBlock, ModelLocationUtils.getModelLocation(columnBlock));
    }

    public static void generatePedestalBlock(BlockModelGenerators blockStateModelGenerator, PedestalBlock pedestalBlock) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(pedestalBlock.fullBlock);
        ModelTemplate model = new ModelTemplate(Optional.of(Id.of("block/pedestal")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        model.create(pedestalBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        pedestalBlock,
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelLocationUtils.getModelLocation(pedestalBlock)
                        ).with(VariantProperties.UV_LOCK, true)
                ).with(PropertyDispatch.property(PedestalBlock.VERTICAL_DIRECTION)
                        .select(Direction.DOWN, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.UP, Variant.variant())
                )
        );
        blockStateModelGenerator.delegateItemModel(pedestalBlock, ModelLocationUtils.getModelLocation(pedestalBlock));
    }

    public static void generateTableBlock(BlockModelGenerators blockStateModelGenerator, TableBlock tableBlock) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(tableBlock.fullBlock);
        ModelTemplate tableModel = new ModelTemplate(Optional.of(Id.of("block/table")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        ModelTemplate tableNoSupportModel = new ModelTemplate(Optional.of(Id.of("block/table_no_support")), Optional.empty(), TextureSlot.BOTTOM, TextureSlot.TOP, TextureSlot.SIDE);
        ResourceLocation tableModelId = tableModel.create(ModelLocationUtils.getModelLocation(tableBlock), texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation noSupportModelId = tableNoSupportModel.create(ModelLocationUtils.getModelLocation(tableBlock, "_no_support"), texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(tableBlock)
                        .with(PropertyDispatch.property(TableBlock.SUPPORT)
                                .select(true, Variant.variant().with(VariantProperties.MODEL, tableModelId))
                                .select(false, Variant.variant().with(VariantProperties.MODEL, noSupportModelId))
                        )
        );
    }

    public void generateVaseBlock(BlockModelGenerators blockStateModelGenerator, VaseBlock vaseBlock) {
        ResourceLocation modelId = new ModelTemplate(
                Optional.of(Id.of("block/vase")),
                Optional.empty(),
                TextureSlot.PARTICLE,
                TextureSlot.TOP,
                TextureSlot.SIDE,
                TextureSlot.BOTTOM
        ).create(
                ModelLocationUtils.getModelLocation(vaseBlock),
                TextureMapping.cubeBottomTop(vaseBlock).put(TextureSlot.PARTICLE, TextureMapping.getBlockTexture(vaseBlock, "_side")
        ), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(vaseBlock, Variant.variant().with(VariantProperties.MODEL, modelId)));
    }

    public void generateWoolSlab(BlockModelGenerators blockStateModelGenerator, DyeColor dyeColor, SlabBlock woolSlabBlock) {
        Block woolBlock = DyeUtils.WOOL_COLORS.get(dyeColor);
        ResourceLocation identifier = ModelLocationUtils.getModelLocation(woolBlock);
        TexturedModel texturedModel = TexturedModel.CUBE.get(woolBlock);
        ResourceLocation identifier2 = ModelTemplates.SLAB_BOTTOM.create(woolSlabBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation identifier3 = ModelTemplates.SLAB_TOP.create(woolSlabBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(woolSlabBlock, identifier2, identifier3, identifier));
    }

    public static PropertyDispatch createUpDefaultRotationStates() {
        return PropertyDispatch.property(BlockStateProperties.FACING)
                .select(Direction.DOWN, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(Direction.UP, Variant.variant())
                .select(Direction.NORTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                .select(Direction.SOUTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.EAST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90));
    }

    public static PropertyDispatch createMouldingOrientationMap(ResourceLocation horizontalId, ResourceLocation verticalId) {
        return PropertyDispatch.property(MouldingBlock.ORIENTATION)
                // horizontal, bottom - west, north, east, south
                .select(0, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(1, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(2, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true))
                .select(3, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                // vertical - west, north, east, south
                .select(4, Variant.variant().with(VariantProperties.MODEL, verticalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(5, Variant.variant().with(VariantProperties.MODEL, verticalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(6, Variant.variant().with(VariantProperties.MODEL, verticalId).with(VariantProperties.UV_LOCK, true))
                .select(7, Variant.variant().with(VariantProperties.MODEL, verticalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                // horizontal, top - west, north, east, south
                .select(8, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(9, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(10, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(11, Variant.variant().with(VariantProperties.MODEL, horizontalId).with(VariantProperties.UV_LOCK, true).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));
    }

    public static PropertyDispatch createCornerOrientationMap() {
        return PropertyDispatch.property(CornerBlock.ORIENTATION)
                // bottom - south-west, north-west, north-east, south-east
                .select(0, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(1, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(2, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(3, Variant.variant())
                // top - south-west, north-west, north-east, south-east
                .select(4, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(5, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(6, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(7, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270));
    }

    public void generateDirtAndGrassSlab(BlockModelGenerators blockStateModelGenerator) {
        //Dirt Slab
        TexturedModel dirtTexturedModel = TexturedModel.CUBE.get(Blocks.DIRT);
        ResourceLocation dirtTexture = dirtTexturedModel.getMapping().get(TextureSlot.ALL);
        ResourceLocation dirtSlab = TexturedModel.createDefault(
                block -> new TextureMapping()
                        .put(TextureSlot.BOTTOM, dirtTexture)
                        .put(TextureSlot.TOP, dirtTexture)
                        .put(TextureSlot.SIDE, dirtTexture),
                ModelTemplates.SLAB_BOTTOM
        ).create(BwtBlocks.DIRT_SLAB.get(), blockStateModelGenerator.modelOutput);
        ResourceLocation snowyDirtSlab = Id.of("block/snowy_dirt_slab");
        ResourceLocation dirtPathSlab = Id.of("block/dirt_path_slab");
        ResourceLocation grassSlab = Id.of("block/grass_slab");
        ResourceLocation snowyGrassSlab = Id.of("block/snowy_grass_slab");
        ResourceLocation myceliumSlab = Id.of("block/mycelium_slab");
        ResourceLocation snowyMyceliumSlab = Id.of("block/snowy_mycelium_slab");
        ResourceLocation podzolSlab = Id.of("block/podzol_slab");
        ResourceLocation snowyPodzolSlab = Id.of("block/snowy_podzol_slab");

        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.DIRT_SLAB.get())
                        .with(
                                PropertyDispatch.property(DirtSlabBlock.SNOWY)
                                        .select(true, Variant.variant().with(VariantProperties.MODEL, snowyDirtSlab))
                                        .select(false, Variant.variant().with(VariantProperties.MODEL, dirtSlab))
                        )

        );

        //Grass Slab
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.GRASS_SLAB.get())
                        .with(
                                PropertyDispatch.property(DirtSlabBlock.SNOWY)
                                        .select(true, Variant.variant().with(VariantProperties.MODEL, snowyGrassSlab))
                                        .select(false, Variant.variant().with(VariantProperties.MODEL, grassSlab))
                        )
        );
        //Mycelium Slab
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.MYCELIUM_SLAB.get())
                        .with(
                                PropertyDispatch.property(DirtSlabBlock.SNOWY)
                                        .select(true, Variant.variant().with(VariantProperties.MODEL, snowyMyceliumSlab))
                                        .select(false, Variant.variant().with(VariantProperties.MODEL, myceliumSlab))
                        )
        );
        //Podzol Slab
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.PODZOL_SLAB.get())
                        .with(
                                PropertyDispatch.property(DirtSlabBlock.SNOWY)
                                        .select(true, Variant.variant().with(VariantProperties.MODEL, snowyPodzolSlab))
                                        .select(false, Variant.variant().with(VariantProperties.MODEL, podzolSlab))
                        )
        );
        //Dirt Path Slab
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(BwtBlocks.DIRT_PATH_SLAB.get(), Variant.variant().with(VariantProperties.MODEL, dirtPathSlab)));
    }

}
