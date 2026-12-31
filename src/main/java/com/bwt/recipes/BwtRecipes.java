package com.bwt.recipes;

import com.bwt.BetterWithTime;
import com.bwt.recipes.block_dispenser_clump.BlockDispenserClumpRecipe;
import com.bwt.recipes.cooking_pots.*;
import com.bwt.recipes.hopper_filter.HopperFilterRecipe;
import com.bwt.recipes.kiln.KilnRecipe;
import com.bwt.recipes.mill_stone.MillStoneRecipe;
import com.bwt.recipes.mob_spawner_conversion.MobSpawnerConversionRecipe;
import com.bwt.recipes.saw.SawRecipe;
import com.bwt.recipes.soul_bottling.SoulBottlingRecipe;
import com.bwt.recipes.soul_forge.SoulForgeRecipe;
import com.bwt.recipes.soul_forge.SoulForgeShapedRecipe;
import com.bwt.recipes.soul_forge.SoulForgeShapelessRecipe;
import com.bwt.recipes.turntable.TurntableRecipe;
import com.bwt.utils.Id;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class BwtRecipes {
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(BuiltInRegistries.RECIPE_TYPE, Id.MOD_ID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, Id.MOD_ID);

    public static final DeferredHolder<RecipeType<?>, RecipeType<BlockDispenserClumpRecipe>> BLOCK_DISPENSER_CLUMP_RECIPE_TYPE = RECIPE_TYPES.register("block_dispenser_clump", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<BlockDispenserClumpRecipe>> BLOCK_DISPENSER_CLUMP_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("block_dispenser_clump", BlockDispenserClumpRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, CauldronRecipeType> CAULDRON_RECIPE_TYPE = RECIPE_TYPES.register("cauldron", CauldronRecipeType::new);
    public static final DeferredHolder<RecipeSerializer<?>, CauldronRecipe.Serializer> CAULDRON_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("cauldron", () -> new CauldronRecipe.Serializer(CauldronRecipe::new));
    public static final DeferredHolder<RecipeType<?>, CrucibleRecipeType> CRUCIBLE_RECIPE_TYPE = RECIPE_TYPES.register("crucible", CrucibleRecipeType::new);
    public static final DeferredHolder<RecipeSerializer<?>, CrucibleRecipe.Serializer> CRUCIBLE_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("crucible", () -> new CrucibleRecipe.Serializer(CrucibleRecipe::new));
    public static final DeferredHolder<RecipeType<?>, StokedCauldronRecipeType> STOKED_CAULDRON_RECIPE_TYPE = RECIPE_TYPES.register("stoked_cauldron", StokedCauldronRecipeType::new);
    public static final DeferredHolder<RecipeSerializer<?>, StokedCauldronRecipe.Serializer> STOKED_CAULDRON_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("stoked_cauldron", () -> new StokedCauldronRecipe.Serializer(StokedCauldronRecipe::new));
    public static final DeferredHolder<RecipeType<?>, StokedCrucibleRecipeType> STOKED_CRUCIBLE_RECIPE_TYPE = RECIPE_TYPES.register("stoked_crucible", StokedCrucibleRecipeType::new);
    public static final DeferredHolder<RecipeSerializer<?>, StokedCrucibleRecipe.Serializer> STOKED_CRUCIBLE_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("stoked_crucible", () -> new StokedCrucibleRecipe.Serializer(StokedCrucibleRecipe::new));
    public static final DeferredHolder<RecipeType<?>, RecipeType<MillStoneRecipe>> MILL_STONE_RECIPE_TYPE = RECIPE_TYPES.register("mill_stone", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, MillStoneRecipe.Serializer> MILL_STONE_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("mill_stone", MillStoneRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<MobSpawnerConversionRecipe>> MOB_SPAWNER_CONVERSION_RECIPE_TYPE = RECIPE_TYPES.register("mob_spawner_conversion", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, MobSpawnerConversionRecipe.Serializer> MOB_SPAWNER_CONVERSION_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("mob_spawner_conversion", MobSpawnerConversionRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<HopperFilterRecipe>> HOPPER_FILTER_RECIPE_TYPE = RECIPE_TYPES.register("hopper_filter", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, HopperFilterRecipe.Serializer> HOPPER_FILTER_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("hopper_filter", HopperFilterRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<SoulBottlingRecipe>> SOUL_BOTTLING_RECIPE_TYPE = RECIPE_TYPES.register("soul_bottling", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, SoulBottlingRecipe.Serializer> SOUL_BOTTLING_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("soul_bottling", SoulBottlingRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<SawRecipe>> SAW_RECIPE_TYPE = RECIPE_TYPES.register("saw", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, SawRecipe.Serializer> SAW_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("saw", SawRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<TurntableRecipe>> TURNTABLE_RECIPE_TYPE = RECIPE_TYPES.register("turntable", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, TurntableRecipe.Serializer> TURNTABLE_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("turntable", TurntableRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<KilnRecipe>> KILN_RECIPE_TYPE = RECIPE_TYPES.register("kiln", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, KilnRecipe.Serializer> KILN_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("kiln", KilnRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<SoulForgeRecipe>> SOUL_FORGE_RECIPE_TYPE = RECIPE_TYPES.register("soul_forge", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, SoulForgeShapedRecipe.Serializer> SOUL_FORGE_SHAPED_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("soul_forge_shaped", SoulForgeShapedRecipe.Serializer::new);
    public static final DeferredHolder<RecipeSerializer<?>, SoulForgeShapelessRecipe.Serializer> SOUL_FORGE_SHAPELESS_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("soul_forge_shapeless", SoulForgeShapelessRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<DisabledRecipe>> DISABLED_RECIPE_TYPE = RECIPE_TYPES.register("disabled", () -> new RecipeType<>() {});
    public static final DeferredHolder<RecipeSerializer<?>, DisabledRecipe.Serializer> DISABLED_RECIPE_SERIALIZER = RECIPE_SERIALIZERS.register("disabled", DisabledRecipe.Serializer::new);

    public static final DeferredRegister<IngredientType<?>> INGREDIENT_TYPES =
          DeferredRegister.create(NeoForgeRegistries.Keys.INGREDIENT_TYPES, BetterWithTime.MOD_ID);

    public static final DeferredHolder<IngredientType<?>, IngredientType<BlockIngredient>> BLOCK_INGREDIENT =
          INGREDIENT_TYPES.register("block_ingredient",
                () -> new IngredientType<>(BlockIngredient.Serializer.CODEC, BlockIngredient.Serializer.PACKET_CODEC));
    public static final DeferredHolder<IngredientType<?>, IngredientType<IngredientWithCount>> INGREDIENT_WITH_COUNT =
          INGREDIENT_TYPES.register("ingredient_with_count",
                () -> new IngredientType<>(IngredientWithCount.Serializer.DISALLOW_EMPTY_CODEC, IngredientWithCount.Serializer.PACKET_CODEC));

    public static void register(IEventBus modEventBus) {
        RECIPE_TYPES.register(modEventBus);
        RECIPE_SERIALIZERS.register(modEventBus);
        INGREDIENT_TYPES.register(modEventBus);
    }
}
