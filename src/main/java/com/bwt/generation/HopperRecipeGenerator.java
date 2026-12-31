package com.bwt.generation;

import com.bwt.blocks.BwtBlocks;
import com.bwt.items.BwtItems;
import com.bwt.recipes.hopper_filter.HopperFilterRecipe;
import com.bwt.recipes.soul_bottling.SoulBottlingRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Items;
import java.util.concurrent.CompletableFuture;

public class HopperRecipeGenerator extends FabricRecipeProvider {
    public HopperRecipeGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        generateHopperFilterRecipes(exporter);
        generateSoulBottlingRecipes(exporter);
    }

    protected void generateHopperFilterRecipes(RecipeOutput exporter) {
        HopperFilterRecipe.JsonBuilder.create().filter(BwtBlocks.WICKER_PANE.get().asItem()).ingredient(Items.GRAVEL).result(Items.SAND).byproduct(Items.FLINT).save(exporter);
        HopperFilterRecipe.JsonBuilder.create().filter(Items.SOUL_SAND).ingredient(BwtItems.GROUND_NETHERRACK.get()).byproduct(BwtItems.HELLFIRE_DUST.get()).soulCount(1).markDefault().save(exporter);
        HopperFilterRecipe.JsonBuilder.create().filter(Items.SOUL_SAND).ingredient(BwtItems.SOUL_DUST.get()).byproduct(BwtItems.SAW_DUST.get()).soulCount(1).save(exporter);
    }

    protected void generateSoulBottlingRecipes(RecipeOutput exporter) {
        SoulBottlingRecipe.JsonBuilder.create().bottle(BwtBlocks.URN.get()).soulCount(8).result(BwtItems.SOUL_URN.get()).markDefault().save(exporter);
    }
}
