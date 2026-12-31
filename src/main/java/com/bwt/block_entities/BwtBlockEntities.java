package com.bwt.block_entities;

import com.bwt.blocks.BwtBlocks;
import com.bwt.blocks.block_dispenser.BlockDispenserBlockEntity;
import com.bwt.blocks.cauldron.CauldronBlockEntity;
import com.bwt.blocks.crucible.CrucibleBlockEntity;
import com.bwt.blocks.mech_hopper.MechHopperBlockEntity;
import com.bwt.blocks.mill_stone.MillStoneBlockEntity;
import com.bwt.blocks.pulley.PulleyBlockEntity;
import com.bwt.blocks.turntable.TurntableBlockEntity;
import com.bwt.blocks.unfired_pottery.UnfiredDecoratedPotBlockEntity;
import com.bwt.utils.Id;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BwtBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Id.MOD_ID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlockDispenserBlockEntity>> BLOCK_DISPENSER = BLOCK_ENTITY_TYPES.register(
            "block_dispenser_block_entity",
            () -> BlockEntityType.Builder.of(BlockDispenserBlockEntity::new, BwtBlocks.BLOCK_DISPENSER.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CauldronBlockEntity>> CAULDRON = BLOCK_ENTITY_TYPES.register(
            "cauldron_block_entity",
            () -> BlockEntityType.Builder.of(CauldronBlockEntity::new, BwtBlocks.CAULDRON.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CrucibleBlockEntity>> CRUCIBLE = BLOCK_ENTITY_TYPES.register(
            "crucible_block_entity",
            () -> BlockEntityType.Builder.of(CrucibleBlockEntity::new, BwtBlocks.CRUCIBLE.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MillStoneBlockEntity>> MILL_STONE = BLOCK_ENTITY_TYPES.register(
            "mill_stone_block_entity",
            () -> BlockEntityType.Builder.of(MillStoneBlockEntity::new, BwtBlocks.MILL_STONE.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PulleyBlockEntity>> PULLEY = BLOCK_ENTITY_TYPES.register(
            "pulley_block_entity",
            () -> BlockEntityType.Builder.of(PulleyBlockEntity::new, BwtBlocks.PULLEY.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MechHopperBlockEntity>> MECH_HOPPER = BLOCK_ENTITY_TYPES.register(
            "mech_hopper_block_entity",
            () -> BlockEntityType.Builder.of(MechHopperBlockEntity::new, BwtBlocks.HOPPER.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<TurntableBlockEntity>> TURNTABLE = BLOCK_ENTITY_TYPES.register(
            "turntable_block_entity",
            () -> BlockEntityType.Builder.of(TurntableBlockEntity::new, BwtBlocks.TURNTABLE.get()).build(null)
    );
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<UnfiredDecoratedPotBlockEntity>> UNFIRED_DECORATED_POT = BLOCK_ENTITY_TYPES.register(
            "unfired_decorated_pot_block_entity",
            () -> BlockEntityType.Builder.of(UnfiredDecoratedPotBlockEntity::new, BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get()).build(null)
    );
}
