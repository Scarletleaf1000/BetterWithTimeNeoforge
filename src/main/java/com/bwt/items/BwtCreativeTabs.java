package com.bwt.items;

import com.bwt.BetterWithTime;
import com.bwt.blocks.BwtBlocks;
import com.bwt.blocks.blood_wood.BloodWoodBlocks;
import com.bwt.entities.CanvasEntity;
import com.bwt.tags.BwtPaintingVariantTags;
import com.bwt.utils.DyeUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Comparator;
import java.util.function.Supplier;

public class BwtCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BetterWithTime.MOD_ID);

    public static final Supplier<CreativeModeTab> BWT_ITEMS_TAB = CREATIVE_MODE_TABS.register("bwt_items_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(BwtBlocks.MILL_STONE.get().asItem()))
                    .title(Component.translatable("creativetab.bwt.bwt_items"))
                    .displayItems((params, output) -> {
                        // --- Tools & weapons ---
                        output.accept(BwtItems.NETHERITE_MATTOCK.get());
                        output.accept(BwtItems.NETHERITE_BATTLE_AXE.get());
                        output.accept(BwtItems.COMPOSITE_BOW.get());
                        output.accept(BwtItems.BROADHEAD_ARROW.get());
                        output.accept(BwtItems.ROTTED_ARROW.get());

                        // --- Mechanical power ---
                        output.accept(BwtItems.WINDMILL.get());
                        output.accept(BwtItems.WATER_WHEEL.get());
                        output.accept(BwtBlocks.HAND_CRANK_ITEM.get());
                        output.accept(BwtBlocks.AXLE_ITEM.get());
                        output.accept(BwtBlocks.CREATIVE_POWER_SOURCE_ITEM.get());
                        output.accept(BwtBlocks.GEAR_BOX_ITEM.get());
                        output.accept(BwtBlocks.REDSTONE_CLUTCH_ITEM.get());
                        output.accept(BwtBlocks.BELLOWS_ITEM.get());
                        output.accept(BwtBlocks.TURNTABLE_ITEM.get());
                        output.accept(BwtBlocks.PULLEY_ITEM.get());
                        output.accept(BwtBlocks.ANCHOR_ITEM.get());
                        output.accept(BwtBlocks.PLATFORM_ITEM.get());

                        // --- Machines & devices ---
                        output.accept(BwtBlocks.MILL_STONE_ITEM.get());
                        output.accept(BwtBlocks.SAW_ITEM.get());
                        output.accept(BwtBlocks.HOPPER_ITEM.get());
                        output.accept(BwtBlocks.BLOCK_DISPENSER_ITEM.get());
                        output.accept(BwtBlocks.DETECTOR_ITEM.get());
                        output.accept(BwtBlocks.BUDDY_ITEM.get());
                        output.accept(BwtBlocks.HIBACHI_ITEM.get());
                        output.accept(BwtBlocks.CAULDRON_ITEM.get());
                        output.accept(BwtBlocks.CRUCIBLE_ITEM.get());
                        output.accept(BwtBlocks.SOUL_FORGE_ITEM.get());
                        output.accept(BwtBlocks.LENS_ITEM.get());
                        output.accept(BwtBlocks.LIGHT_BLOCK_ITEM.get());
                        output.accept(BwtBlocks.MINING_CHARGE_ITEM.get());
                        output.accept(BwtBlocks.SCREW_PUMP_ITEM.get());
                        output.accept(BwtBlocks.AQUEDUCT_ITEM.get());

                        // --- Redstone extras ---
                        output.accept(BwtBlocks.OBSIDIAN_PRESSURE_PLATE_ITEM.get());
                        output.accept(BwtBlocks.STONE_DETECTOR_RAIL_ITEM.get());
                        output.accept(BwtBlocks.OBSIDIAN_DETECTOR_RAIL_ITEM.get());

                        // --- Pottery & planters ---
                        output.accept(BwtBlocks.PLANTER_ITEM.get());
                        output.accept(BwtBlocks.SOIL_PLANTER_ITEM.get());
                        output.accept(BwtBlocks.SOUL_SAND_PLANTER_ITEM.get());
                        output.accept(BwtBlocks.GRASS_PLANTER_ITEM.get());
                        output.accept(BwtBlocks.URN_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_CRUCIBLE_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_PLANTER_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_VASE_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_URN_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_FLOWER_POT_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_DECORATED_POT_ITEM.get());
                        output.accept(BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS_ITEM.get());

                        // --- Vases & wool slabs ---
                        DyeUtils.streamColorItemsSorted(BwtBlocks.vaseBlocks)
                                .forEach(vase -> output.accept(vase.asItem().getDefaultInstance()));
                        DyeUtils.streamColorItemsSorted(BwtBlocks.woolSlabBlocks)
                                .forEach(slab -> output.accept(slab.asItem().getDefaultInstance()));

                        // --- Blood wood ---
                        output.accept(BloodWoodBlocks.LOG.get());
                        output.accept(BloodWoodBlocks.WOOD.get());
                        output.accept(BloodWoodBlocks.STRIPPED_LOG.get());
                        output.accept(BloodWoodBlocks.STRIPPED_WOOD.get());
                        output.accept(BloodWoodBlocks.PLANKS.get());
                        output.accept(BloodWoodBlocks.STAIRS.get());
                        output.accept(BloodWoodBlocks.SLAB.get());
                        output.accept(BloodWoodBlocks.FENCE.get());
                        output.accept(BloodWoodBlocks.FENCE_GATE.get());
                        output.accept(BloodWoodBlocks.DOOR.get());
                        output.accept(BloodWoodBlocks.TRAPDOOR.get());
                        output.accept(BloodWoodBlocks.PRESSURE_PLATE.get());
                        output.accept(BloodWoodBlocks.BUTTON.get());
                        output.accept(BloodWoodBlocks.LEAVES.get());
                        output.accept(BloodWoodBlocks.SAPLING.get());

                        // --- Mini blocks (siding, moulding, corner, column, pedestal, table) ---
                        for (int i = 0; i < BwtBlocks.sidingBlocks.size(); i++) {
                            output.accept(BwtBlocks.sidingBlocks.get(i).asItem());
                            output.accept(BwtBlocks.mouldingBlocks.get(i).asItem());
                            output.accept(BwtBlocks.cornerBlocks.get(i).asItem());
                            output.accept(BwtBlocks.columnBlocks.get(i).asItem());
                            output.accept(BwtBlocks.pedestalBlocks.get(i).asItem());
                            output.accept(BwtBlocks.tableBlocks.get(i).asItem());
                        }

                        // --- Building blocks ---
                        output.accept(BwtBlocks.COMPANION_CUBE_ITEM.get());
                        output.accept(BwtBlocks.COMPANION_SLAB_ITEM.get());
                        output.accept(BwtBlocks.GRATE_ITEM.get());
                        output.accept(BwtBlocks.SLATS_ITEM.get());
                        output.accept(BwtBlocks.WICKER_PANE_ITEM.get());
                        output.accept(BwtBlocks.WICKER_ITEM.get());
                        output.accept(BwtBlocks.WICKER_SLAB_ITEM.get());
                        output.accept(BwtBlocks.SOAP_ITEM.get());
                        output.accept(BwtBlocks.DUNG_ITEM.get());
                        output.accept(BwtBlocks.PADDING_ITEM.get());
                        output.accept(BwtBlocks.ROPE_COIL_ITEM.get());
                        output.accept(BwtBlocks.CONCENTRATED_HELLFIRE_ITEM.get());
                        output.accept(BwtBlocks.VINE_TRAP_ITEM.get());

                        // --- Dirt slab family ---
                        output.accept(BwtBlocks.DIRT_SLAB_ITEM.get());
                        output.accept(BwtBlocks.DIRT_PATH_SLAB_ITEM.get());
                        output.accept(BwtBlocks.GRASS_SLAB_ITEM.get());
                        output.accept(BwtBlocks.MYCELIUM_SLAB_ITEM.get());
                        output.accept(BwtBlocks.PODZOL_SLAB_ITEM.get());

                        // --- Natural ---
                        output.accept(BwtBlocks.NETHER_GROTH_ITEM.get());
                        output.accept(BwtItems.HEMP_SEEDS.get());

                        // --- Canvas (plain + all painting variants) ---
                        output.accept(BwtItems.CANVAS.get());
                        params.holders().lookup(Registries.PAINTING_VARIANT).ifPresent(registryWrapper -> {
                            RegistryOps<Tag> registryOps = params.holders().createSerializationContext(NbtOps.INSTANCE);
                            registryWrapper.listElements()
                                    .sorted(Comparator.comparing(
                                            Holder::value,
                                            Comparator.comparingInt(PaintingVariant::area).thenComparing(PaintingVariant::width)
                                    ))
                                    .forEach(canvasVariantEntry -> {
                                        CustomData nbtComponent = CustomData.EMPTY
                                                .update(registryOps, CanvasEntity.VARIANT_MAP_CODEC, canvasVariantEntry)
                                                .getOrThrow()
                                                .update(nbt -> nbt.putString("id", "bwt:canvas"));
                                        ItemStack itemStack = new ItemStack(BwtItems.CANVAS.get());
                                        itemStack.set(DataComponents.ENTITY_DATA, nbtComponent);
                                        output.accept(itemStack);
                                    });
                        });

                        // --- Food ---
                        output.accept(BwtItems.WOLF_CHOP.get());
                        output.accept(BwtItems.COOKED_WOLF_CHOP.get());
                        output.accept(BwtItems.DONUT.get());
                        output.accept(BwtItems.KIBBLE.get());
                        output.accept(BwtItems.RAW_EGG.get());
                        output.accept(BwtItems.POACHED_EGG.get());
                        output.accept(BwtItems.FRIED_EGG.get());
                        output.accept(BwtItems.FOUL_FOOD.get());

                        // --- Ingredients & materials ---
                        output.accept(BwtItems.HEMP.get());
                        output.accept(BwtItems.HEMP_FIBER.get());
                        output.accept(BwtItems.DUNG.get());
                        output.accept(BwtItems.ROPE.get());
                        output.accept(BwtItems.GEAR.get());
                        output.accept(BwtItems.FLOUR.get());
                        output.accept(BwtItems.SCOURED_LEATHER.get());
                        output.accept(BwtItems.TANNED_LEATHER.get());
                        output.accept(BwtItems.FILAMENT.get());
                        output.accept(BwtItems.FABRIC.get());
                        output.accept(BwtItems.SAIL.get());
                        output.accept(BwtItems.GROUND_NETHERRACK.get());
                        output.accept(BwtItems.SAW_DUST.get());
                        output.accept(BwtItems.SOUL_DUST.get());
                        output.accept(BwtItems.HELLFIRE_DUST.get());
                        output.accept(BwtItems.CONCENTRATED_HELLFIRE.get());
                        output.accept(BwtItems.POTASH.get());
                        output.accept(BwtItems.COAL_DUST.get());
                        output.accept(BwtItems.BROADHEAD.get());
                        output.accept(BwtItems.NETHERCOAL.get());
                        output.accept(BwtItems.REDSTONE_EYE.get());
                        output.accept(BwtItems.HAFT.get());
                        output.accept(BwtItems.ARMOR_PLATE.get());
                        output.accept(BwtItems.DYNAMITE.get());
                        output.accept(BwtItems.GLUE.get());
                        output.accept(BwtItems.PADDING.get());
                        output.accept(BwtItems.SCREW.get());
                        output.accept(BwtItems.STRAP.get());
                        output.accept(BwtItems.BELT.get());
                        output.accept(BwtItems.SOUL_URN.get());
                        output.accept(BwtItems.SOAP.get());
                        output.accept(BwtItems.TALLOW.get());
                        output.accept(BwtItems.WOOD_BLADE.get());
                        output.accept(BwtItems.CEMENT_BUCKET.get());
                        output.accept(BwtItems.BREEDING_HARNESS.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
