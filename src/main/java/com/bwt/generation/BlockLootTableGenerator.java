package com.bwt.generation;

import com.bwt.blocks.BwtBlocks;
import com.bwt.blocks.HempCropBlock;
import com.bwt.items.BwtItems;
import com.bwt.utils.DyeUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import java.util.concurrent.CompletableFuture;

public class BlockLootTableGenerator extends FabricBlockLootTableProvider {
    public BlockLootTableGenerator(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(BwtBlocks.AQUEDUCT.get());
        dropSelf(BwtBlocks.ANCHOR.get());
//        addDrop(BwtBlocks.anvilBlock);
        dropSelf(BwtBlocks.AXLE.get());
        dropOther(BwtBlocks.AXLE_POWER_SOURCE.get(), BwtBlocks.AXLE.get());
//        addDrop(BwtBlocks.barrelBlock);
        dropSelf(BwtBlocks.BELLOWS.get());
        dropSelf(BwtBlocks.BLOCK_DISPENSER.get());

        dropSelf(BloodWoodBlocks.LOG.get());
        dropSelf(BloodWoodBlocks.STRIPPED_LOG.get());
        dropSelf(BloodWoodBlocks.WOOD.get());
        dropSelf(BloodWoodBlocks.STRIPPED_WOOD.get());

        add(BloodWoodBlocks.LEAVES.get(), block -> createLeavesDrops(block, BloodWoodBlocks.SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        dropSelf(BloodWoodBlocks.SAPLING.get());
        dropPottedContents(BloodWoodBlocks.POTTED_SAPLING.get());
        dropSelf(BloodWoodBlocks.PLANKS.get());
        dropSelf(BloodWoodBlocks.BUTTON.get());
        dropSelf(BloodWoodBlocks.FENCE.get());
        dropSelf(BloodWoodBlocks.FENCE_GATE.get());
        dropSelf(BloodWoodBlocks.PRESSURE_PLATE.get());
        add(BloodWoodBlocks.SLAB.get(), this::createSlabItemTable);
        dropSelf(BloodWoodBlocks.STAIRS.get());
        dropSelf(BloodWoodBlocks.DOOR.get());
        dropSelf(BloodWoodBlocks.TRAPDOOR.get());

        dropSelf(BwtBlocks.BUDDY.get());
        dropSelf(BwtBlocks.CAULDRON.get());
//        addDrop(BwtBlocks.canvasBlock);
        dropSelf(BwtBlocks.COMPANION_CUBE.get());
        dropSelf(BwtBlocks.COMPANION_SLAB.get());
        dropSelf(BwtBlocks.CRUCIBLE.get());
        dropSelf(BwtBlocks.DETECTOR.get());
        dropSelf(BwtBlocks.GEAR_BOX.get());
        dropSelf(BwtBlocks.REDSTONE_CLUTCH.get());
        dropSelf(BwtBlocks.GRATE.get());
        dropSelf(BwtBlocks.HAND_CRANK.get());
        addHempDrop();
        dropSelf(BwtBlocks.HIBACHI.get());
        dropSelf(BwtBlocks.HOPPER.get());
//        addDrop(BwtBlocks.infernalEnchanterBlock);
        dropOther(BwtBlocks.KILN.get(), Blocks.BRICKS);
        dropSelf(BwtBlocks.LENS.get());
        dropSelf(BwtBlocks.LIGHT_BLOCK.get());
        dropSelf(BwtBlocks.MILL_STONE.get());
        dropSelf(BwtBlocks.MINING_CHARGE.get());
//        addDrop(BwtBlocks.netherGrothBlock);
        dropSelf(BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get());
        dropSelf(BwtBlocks.OBSIDIAN_PRESSURE_PLATE.get());
        dropSelf(BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get());
        dropSelf(BwtBlocks.PLANTER.get());
        dropSelf(BwtBlocks.SOUL_FORGE.get());
        dropSelf(BwtBlocks.SOIL_PLANTER.get());
        dropSelf(BwtBlocks.SOUL_SAND_PLANTER.get());
        dropSelf(BwtBlocks.GRASS_PLANTER.get());
        dropSelf(BwtBlocks.PLATFORM.get());
        dropSelf(BwtBlocks.PULLEY.get());
        dropSelf(BwtBlocks.ROPE.get());
        dropSelf(BwtBlocks.ROPE_COIL.get());
        dropSelf(BwtBlocks.SAW.get());
        dropSelf(BwtBlocks.SCREW_PUMP.get());
        dropSelf(BwtBlocks.SLATS.get());
//        addDrop(BwtBlocks.stakeBlock);
        dropSelf(BwtBlocks.STOKED_FIRE.get());
        dropSelf(BwtBlocks.STONE_DETECTOR_RAIL.get());
        dropSelf(BwtBlocks.TURNTABLE.get());
        dropSelf(BwtBlocks.UNFIRED_CRUCIBLE.get());
        dropSelf(BwtBlocks.UNFIRED_PLANTER.get());
        dropSelf(BwtBlocks.UNFIRED_VASE.get());
        dropSelf(BwtBlocks.UNFIRED_URN.get());
        dropSelf(BwtBlocks.UNFIRED_FLOWER_POT.get());
        dropSelf(BwtBlocks.UNFIRED_DECORATED_POT.get());
        add(BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get(), this::unfiredDecoratedPotBlockWithSherdsDrops);
        dropSelf(BwtBlocks.URN.get());
        dropSelf(BwtBlocks.WICKER_PANE.get());
        dropSelf(BwtBlocks.WICKER.get());
        add(BwtBlocks.WICKER_SLAB.get(), this::createSlabItemTable);
        dropSelf(BwtBlocks.VINE_TRAP.get());
        DyeUtils.streamColorItemsSorted(BwtBlocks.woolSlabBlocks).forEach(block -> add(block, this::createSlabItemTable));
        DyeUtils.streamColorItemsSorted(BwtBlocks.vaseBlocks).forEach(this::dropWhenSilkTouch);
        BwtBlocks.sidingBlocks.forEach(this::dropSelf);
        BwtBlocks.mouldingBlocks.forEach(this::dropSelf);
        BwtBlocks.cornerBlocks.forEach(this::dropSelf);
        BwtBlocks.columnBlocks.forEach(this::dropSelf);
        BwtBlocks.pedestalBlocks.forEach(this::dropSelf);
        BwtBlocks.tableBlocks.forEach(this::dropSelf);
        dropSelf(BwtBlocks.DIRT_SLAB.get());
        dropOther(BwtBlocks.DIRT_PATH_SLAB.get(), BwtBlocks.DIRT_SLAB.get());
        add(BwtBlocks.GRASS_SLAB.get(), createSingleItemTableWithSilkTouch(BwtBlocks.GRASS_SLAB.get(), BwtBlocks.DIRT_SLAB.get()));
        add(BwtBlocks.MYCELIUM_SLAB.get(), createSingleItemTableWithSilkTouch(BwtBlocks.MYCELIUM_SLAB.get(), BwtBlocks.DIRT_SLAB.get()));
        add(BwtBlocks.PODZOL_SLAB.get(), createSingleItemTableWithSilkTouch(BwtBlocks.PODZOL_SLAB.get(), BwtBlocks.DIRT_SLAB.get()));
    }

    private void addHempDrop() {
        HolderLookup.RegistryLookup<Enchantment> enchantmentRegistry = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        add(
                BwtBlocks.HEMP_CROP.get(),
                applyExplosionDecay(
                        BwtBlocks.HEMP_CROP.get(),
                        LootTable.lootTable()
                                .withPool(LootPool.lootPool()
                                        // If fully grown, drop hemp item
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(BwtBlocks.HEMP_CROP.get())
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(HempCropBlock.AGE, HempCropBlock.MAX_AGE))
                                        ).add(LootItem.lootTableItem(BwtItems.HEMP.get()))
                                ).withPool(LootPool.lootPool()
                                        // Regardless of growth, drop some seeds
                                        .add(LootItem.lootTableItem(BwtItems.HEMP_SEEDS.get())
                                                .when(LootItemRandomChanceCondition.randomChance(0.5f))
                                                .apply(ApplyBonusCount.addBonusBinomialDistributionCount(enchantmentRegistry.getOrThrow(Enchantments.FORTUNE), 0.5f, 0))
                                        )
                                )
                )
        );
    }

    private LootTable.Builder unfiredDecoratedPotBlockWithSherdsDrops(Block block) {
        return LootTable.lootTable()
                .withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(
                                        LootItem.lootTableItem(block)
                                                .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                                                        .include(DataComponents.POT_DECORATIONS)
                                                )
                                )
                );
    }

}
