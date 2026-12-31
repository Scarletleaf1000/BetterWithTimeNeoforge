package com.bwt.generation;

import com.bwt.blocks.BwtBlocks;
import com.bwt.recipes.turntable.TurntableRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import java.util.concurrent.CompletableFuture;

public class TurntableRecipeGenerator extends FabricRecipeProvider {
    public TurntableRecipeGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        TurntableRecipe.JsonBuilder.create(Blocks.CLAY, BwtBlocks.UNFIRED_DECORATED_POT.get()).markDefault().save(exporter);
        TurntableRecipe.JsonBuilder.create(BwtBlocks.UNFIRED_DECORATED_POT.get(), BwtBlocks.UNFIRED_CRUCIBLE.get()).drops(Items.CLAY_BALL).markDefault().save(exporter);
        TurntableRecipe.JsonBuilder.create(BwtBlocks.UNFIRED_CRUCIBLE.get(), BwtBlocks.UNFIRED_PLANTER.get()).markDefault().save(exporter);
        TurntableRecipe.JsonBuilder.create(BwtBlocks.UNFIRED_PLANTER.get(), BwtBlocks.UNFIRED_VASE.get()).drops(Items.CLAY_BALL).markDefault().save(exporter);
        TurntableRecipe.JsonBuilder.create(BwtBlocks.UNFIRED_VASE.get(), BwtBlocks.UNFIRED_URN.get()).drops(Items.CLAY_BALL).markDefault().save(exporter);
        TurntableRecipe.JsonBuilder.create(BwtBlocks.UNFIRED_URN.get(), BwtBlocks.UNFIRED_FLOWER_POT.get()).markDefault().save(exporter);
        TurntableRecipe.JsonBuilder.create(BwtBlocks.UNFIRED_FLOWER_POT.get(), Blocks.AIR).drops(Items.CLAY_BALL).save(exporter);
    }
}
