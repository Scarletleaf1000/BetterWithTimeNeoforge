package com.bwt.generation;

import com.bwt.blocks.*;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.blockstates.PropertyDispatch;
import net.minecraft.data.models.blockstates.Variant;
import net.minecraft.data.models.blockstates.VariantProperties;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.data.models.model.TextureSlot;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.Half;

public class ProgrammerArtModelGenerator extends ModelGenerator {
    public ProgrammerArtModelGenerator(FabricDataOutput generator) {
        super(generator);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        generateGrothedNetherrack(blockStateModelGenerator);
        blockStateModelGenerator.createTrivialBlock(BwtBlocks.CONCENTRATED_HELLFIRE.get(), TexturedModel.CUBE);
        generatePaneBlock(blockStateModelGenerator, BwtBlocks.GRATE.get());
        generatePaneBlock(blockStateModelGenerator, BwtBlocks.SLATS.get());
        generatePaneBlock(blockStateModelGenerator, BwtBlocks.WICKER_PANE.get());
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator
                .multiVariant(BwtBlocks.LENS.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                TexturedModel.createDefault(TextureMapping::commandBlock, ModelTemplates.COMMAND_BLOCK)
                                        .create(BwtBlocks.LENS.get(), blockStateModelGenerator.modelOutput)
                        )
                ).with(BlockModelGenerators.createFacingDispatch())
        );
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.SAW.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelLocationUtils.getModelLocation(BwtBlocks.SAW.get())
                        )
                ).with(createUpDefaultRotationStates())
        );
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(BwtBlocks.SOAP.get(), Variant.variant().with(VariantProperties.MODEL, TexturedModel.createDefault(block -> TextureMapping.orientableCubeOnlyTop(block).put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_side")), ModelTemplates.CUBE_ORIENTABLE).create(BwtBlocks.SOAP.get(), blockStateModelGenerator.modelOutput)))
                        .with(BlockModelGenerators.createFacingDispatch())
        );
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator
                .multiVariant(BwtBlocks.VINE_TRAP.get())
                .with(
                        PropertyDispatch.property(VineTrapBlock.HALF)
                                .select(Half.BOTTOM, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.VINE_TRAP.get())))
                                .select(Half.TOP, Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(BwtBlocks.VINE_TRAP.get())).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                )
        );
        TexturedModel.ORIENTABLE.create(BwtBlocks.BELLOWS.get(), blockStateModelGenerator.modelOutput);
        ModelTemplates.SLAB_BOTTOM.create(BwtBlocks.WICKER_SLAB.get(), TexturedModel.CUBE.get(BwtBlocks.WICKER.get()).getMapping(), blockStateModelGenerator.modelOutput);
        ModelTemplates.SLAB_TOP.create(BwtBlocks.WICKER_SLAB.get(), TexturedModel.CUBE.get(BwtBlocks.WICKER.get()).getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(BwtBlocks.KILN.get(), Variant.variant().with(VariantProperties.MODEL, ModelLocationUtils.getModelLocation(Blocks.BRICKS))));
    }

    public void generateGrothedNetherrack(BlockModelGenerators blockStateModelGenerator) {
        TexturedModel netherrackTexturedModel = TexturedModel.CUBE.get(Blocks.NETHERRACK);
        ResourceLocation netherrackTexture = netherrackTexturedModel.getMapping().get(TextureSlot.ALL);
        TextureMapping grothedNetherrackTextureMap = new TextureMapping()
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(BwtBlocks.GROTHED_NETHERRACK.get(), "_side"))
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(BwtBlocks.GROTHED_NETHERRACK.get(), "_top"))
                .put(TextureSlot.BOTTOM, netherrackTexture);
        blockStateModelGenerator.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(
                        BwtBlocks.GROTHED_NETHERRACK.get(),
                        Variant.variant().with(
                                VariantProperties.MODEL,
                                ModelTemplates.CUBE_BOTTOM_TOP.create(
                                        BwtBlocks.GROTHED_NETHERRACK.get(),
                                        grothedNetherrackTextureMap,
                                        blockStateModelGenerator.modelOutput
                                )
                        )
                )
        );
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
    }
}
