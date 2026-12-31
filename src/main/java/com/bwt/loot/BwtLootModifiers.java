package com.bwt.loot;

import com.bwt.blocks.mining_charge.MiningChargeExplosion;
import com.bwt.items.BwtItems;
import com.bwt.utils.Id;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.advancements.critereon.EntityFlagsPredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class BwtLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Id.MOD_ID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<BwtLootModifier>> BWT_LOOT_MODIFIER =
            LOOT_MODIFIERS.register("bwt_loot_modifier", () -> BwtLootModifier.CODEC);

    public static class BwtLootModifier extends LootModifier {
        public static final MapCodec<BwtLootModifier> CODEC = RecordCodecBuilder.mapCodec(inst -> codecStart(inst).apply(inst, BwtLootModifier::new));

        private static final LootItemCondition ON_FIRE_CONDITION = LootItemEntityPropertyCondition.hasProperties(
                LootContext.EntityTarget.THIS,
                EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(true))
        ).build();

        protected BwtLootModifier(LootItemCondition[] conditionsIn) {
            super(conditionsIn);
        }

        @Override
        protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
            // Wolves drop wolf chops, cooked if they died on fire, plus extra from looting
            if (context.getParamOrNull(LootContextParams.ORIGIN) != null
                    && context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof net.minecraft.world.entity.animal.Wolf) {
                int count = 1 + context.getRandom().nextInt(3);
                int looting = 0;
                if (context.getParamOrNull(LootContextParams.ATTACKING_ENTITY) instanceof LivingEntity living) {
                    looting = EnchantmentHelper.getEnchantmentLevel(
                          context.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LOOTING),
                          living
                    );
                }
                generatedLoot.add(new ItemStack(
                        ON_FIRE_CONDITION.test(context) ? BwtItems.COOKED_WOLF_CHOP.get() : BwtItems.WOLF_CHOP.get(),
                        Math.min(count + looting, 4)
                ));
            }
            // Cobblestone becomes gravel when blown up by a mining charge
            if (MiningChargeExplosion.LOOT_CONDITION.test(context)) {
                generatedLoot.removeIf(stack -> stack.is(Blocks.COBBLESTONE.asItem()));
                generatedLoot.add(new ItemStack(Items.GRAVEL));
            }
            return generatedLoot;
        }

        @Override
        public MapCodec<? extends IGlobalLootModifier> codec() {
            return CODEC;
        }
    }
}
