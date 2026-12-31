package com.bwt.generation;

import com.bwt.utils.Id;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class BwtConfiguredFeatures {
   public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOD_WOOD_KEY =
         ResourceKey.create(Registries.CONFIGURED_FEATURE, Id.of("blood_wood"));
}
