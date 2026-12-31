package com.bwt.items;

import com.bwt.blocks.BwtBlocks;
import com.bwt.entities.WaterWheelEntity;
import com.bwt.entities.WindmillEntity;
import com.bwt.entities.CanvasEntity;
import com.bwt.tags.BwtPaintingVariantTags;
import com.bwt.utils.Id;
import com.bwt.utils.LockableItemSettings;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Comparator;
import java.util.function.Predicate;

public class BwtItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Id.MOD_ID);

    public static final DeferredItem<CementBucketItem> CEMENT_BUCKET = ITEMS.register("cement_bucket", () -> new CementBucketItem(new Item.Properties()));
    public static final DeferredItem<Item> ARMOR_PLATE = ITEMS.register("armor_plate", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BELT = ITEMS.register("belt", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BREEDING_HARNESS = ITEMS.register("breeding_harness", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BROADHEAD = ITEMS.register("broadhead", () -> new Item(new Item.Properties()));
    public static final DeferredItem<BroadheadArrowItem> BROADHEAD_ARROW = ITEMS.register("broadhead_arrow", () -> new BroadheadArrowItem(new Item.Properties()));
    public static final DeferredItem<CanvasItem> CANVAS = ITEMS.register("canvas", () -> new CanvasItem(new Item.Properties()));
    public static final DeferredItem<Item> COAL_DUST = ITEMS.register("coal_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<CompositeBowItem> COMPOSITE_BOW = ITEMS.register("composite_bow", () -> new CompositeBowItem(new Item.Properties().durability(576)));
    public static final DeferredItem<Item> CONCENTRATED_HELLFIRE = ITEMS.register("concentrated_hellfire", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COOKED_WOLF_CHOP = ITEMS.register("cooked_wolf_chop", () -> new Item(new Item.Properties().food(Foods.COOKED_PORKCHOP)));
    public static final DeferredItem<Item> DONUT = ITEMS.register("donut", () -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(1)
                    .saturationModifier(0.5f)
                    .fast()
                    .alwaysEdible()
                    .build())
    ));
    public static final DeferredItem<DungItem> DUNG = ITEMS.register("dung", () -> new DungItem(new Item.Properties()));
    public static final DeferredItem<DynamiteItem> DYNAMITE = ITEMS.register("dynamite", () -> new DynamiteItem(new Item.Properties()));
    public static final DeferredItem<Item> FABRIC = ITEMS.register("fabric", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FILAMENT = ITEMS.register("filament", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FLOUR = ITEMS.register("flour", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FOUL_FOOD = ITEMS.register("foul_food", () -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(1)
                    .effect(new MobEffectInstance(MobEffects.POISON, 20 * 30, 0), 0.8f)
                    .build())
    ));
    public static final DeferredItem<Item> FRIED_EGG = ITEMS.register("fried_egg", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build())));
    public static final DeferredItem<Item> GEAR = ITEMS.register("gear", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GLUE = ITEMS.register("glue", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GROUND_NETHERRACK = ITEMS.register("ground_netherrack", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HAFT = ITEMS.register("haft", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HELLFIRE_DUST = ITEMS.register("hellfire_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HEMP_FIBER = ITEMS.register("hemp_fiber", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> HEMP = ITEMS.register("hemp", () -> new Item(new Item.Properties()));
    public static final DeferredItem<HempSeedsItem> HEMP_SEEDS = ITEMS.register("hemp_seeds", () -> new HempSeedsItem(BwtBlocks.HEMP_CROP.get(), new Item.Properties()));
    public static final DeferredItem<Item> KIBBLE = ITEMS.register("kibble", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> NETHERCOAL = ITEMS.register("nethercoal", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PADDING = ITEMS.register("padding", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> POACHED_EGG = ITEMS.register("poached_egg", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.25f).build())));
    public static final DeferredItem<Item> POTASH = ITEMS.register("potash", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_EGG = ITEMS.register("raw_egg", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.25f).build())));
    public static final DeferredItem<Item> REDSTONE_EYE = ITEMS.register("redstone_eye", () -> new Item(new Item.Properties()));
    public static final DeferredItem<MattockItem> NETHERITE_MATTOCK = ITEMS.register("netherite_mattock", () -> new MattockItem(Tiers.NETHERITE, new Item.Properties().fireResistant().attributes(PickaxeItem.createAttributes(Tiers.NETHERITE, 1, -3.0f))));
    public static final DeferredItem<BattleAxeItem> NETHERITE_BATTLE_AXE = ITEMS.register("netherite_battle_axe", () -> new BattleAxeItem(Tiers.NETHERITE, new LockableItemSettings().attributes(AxeItem.createAttributes(Tiers.NETHERITE, 3, -2.4f))));
    public static final DeferredItem<RopeItem> ROPE = ITEMS.register("rope", () -> new RopeItem(new Item.Properties()));
    public static final DeferredItem<RottedArrowItem> ROTTED_ARROW = ITEMS.register("rotted_arrow", () -> new RottedArrowItem(new Item.Properties()));
    public static final DeferredItem<Item> SAIL = ITEMS.register("sail", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> SAW_DUST = ITEMS.register("saw_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SCOURED_LEATHER = ITEMS.register("scoured_leather", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SCREW = ITEMS.register("screw", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOAP = ITEMS.register("soap", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SOUL_DUST = ITEMS.register("soul_dust", () -> new Item(new Item.Properties()));
    public static final DeferredItem<SoulUrnItem> SOUL_URN = ITEMS.register("soul_urn", () -> new SoulUrnItem(new Item.Properties()));
    public static final DeferredItem<Item> STRAP = ITEMS.register("strap", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TALLOW = ITEMS.register("tallow", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TANNED_LEATHER = ITEMS.register("tanned_leather", () -> new Item(new Item.Properties()));
    public static final DeferredItem<HorizontalMechPowerSourceItem> WATER_WHEEL = ITEMS.register("water_wheel", () -> new HorizontalMechPowerSourceItem(
            WaterWheelEntity::new,
            new Item.Properties().stacksTo(1)
    ));
    public static final DeferredItem<HorizontalMechPowerSourceItem> WINDMILL = ITEMS.register("windmill", () -> new HorizontalMechPowerSourceItem(
            WindmillEntity::new,
            new Item.Properties().stacksTo(1)
    ));
    public static final DeferredItem<Item> WOLF_CHOP = ITEMS.register("wolf_chop", () -> new Item(new Item.Properties().food(Foods.PORKCHOP)));
    public static final DeferredItem<Item> WOOD_BLADE = ITEMS.register("wood_blade", () -> new Item(new Item.Properties()));

    private static CreativeModeTab.TabVisibility vis() {
        return CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
    }

    private static void insertAfter(BuildCreativeModeTabContentsEvent event, ItemLike anchor, ItemLike... inserted) {
        ItemStack anchorStack = new ItemStack(anchor);
        for (ItemLike item : inserted) {
            event.insertAfter(anchorStack, new ItemStack(item), vis());
        }
    }

    public static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            insertAfter(event, Items.NETHERITE_PICKAXE, NETHERITE_MATTOCK.get());
            insertAfter(event, Items.NETHERITE_AXE, NETHERITE_BATTLE_AXE.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            insertAfter(event, Items.NETHERITE_AXE, NETHERITE_BATTLE_AXE.get());
            insertAfter(event, Items.BOW, COMPOSITE_BOW.get());
            insertAfter(event, Items.ARROW, BROADHEAD_ARROW.get(), ROTTED_ARROW.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(WINDMILL.get());
            event.accept(WATER_WHEEL.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            insertAfter(event, Items.COOKED_PORKCHOP, WOLF_CHOP.get());
            insertAfter(event, WOLF_CHOP.get(), COOKED_WOLF_CHOP.get());
            insertAfter(event, Items.BREAD, DONUT.get());
            event.accept(KIBBLE.get());
            insertAfter(event, Items.DRIED_KELP, RAW_EGG.get(), POACHED_EGG.get(), FRIED_EGG.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            insertAfter(event, Items.WHEAT_SEEDS, HEMP_SEEDS.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            insertAfter(event, Items.WHEAT, HEMP.get());
            event.accept(HEMP_FIBER.get());
            event.accept(DUNG.get());
            event.accept(ROPE.get());
            event.accept(GEAR.get());
            event.accept(FLOUR.get());
            event.accept(SCOURED_LEATHER.get());
            event.accept(TANNED_LEATHER.get());
            event.accept(FILAMENT.get());
            event.accept(FABRIC.get());
            event.accept(SAIL.get());
            event.accept(GROUND_NETHERRACK.get());
            event.accept(SAW_DUST.get());
            event.accept(SOUL_DUST.get());
            event.accept(HELLFIRE_DUST.get());
            event.accept(CONCENTRATED_HELLFIRE.get());
            event.accept(POTASH.get());
            event.accept(COAL_DUST.get());
            event.accept(BROADHEAD.get());
            event.accept(NETHERCOAL.get());
            event.accept(REDSTONE_EYE.get());
            event.accept(HAFT.get());
            event.accept(ARMOR_PLATE.get());
            event.accept(DYNAMITE.get());
            event.accept(GLUE.get());
            event.accept(PADDING.get());
            event.accept(SCREW.get());
            event.accept(STRAP.get());
            event.accept(BELT.get());
            event.accept(SOUL_URN.get());
            event.accept(SOAP.get());
            event.accept(TALLOW.get());
            event.accept(WOOD_BLADE.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            insertAfter(event, Items.GLOW_ITEM_FRAME, CANVAS.get());
            event.getParameters().holders()
                    .lookup(Registries.PAINTING_VARIANT)
                    .ifPresent(
                            registryWrapper -> addCanvases(
                                    event,
                                    event.getParameters().holders(),
                                    registryWrapper,
                                    registryEntry -> registryEntry.is(BwtPaintingVariantTags.CANVAS_PLACEABLE)
                            )
                    );
        }
        else if (event.getTabKey() == CreativeModeTabs.OP_BLOCKS) {
            event.getParameters().holders()
                    .lookup(Registries.PAINTING_VARIANT)
                    .ifPresent(
                            registryWrapper -> addCanvases(
                                    event,
                                    event.getParameters().holders(),
                                    registryWrapper,
                                    registryEntry -> !registryEntry.is(BwtPaintingVariantTags.CANVAS_PLACEABLE)
                            )
                    );
        }
    }

    private static void addCanvases(
            BuildCreativeModeTabContentsEvent event,
            HolderLookup.Provider registryLookup,
            HolderLookup.RegistryLookup<PaintingVariant> registryWrapper,
            Predicate<Holder<PaintingVariant>> filter
    ) {
        RegistryOps<Tag> registryOps = registryLookup.createSerializationContext(NbtOps.INSTANCE);
        registryWrapper.listElements()
                .filter(filter)
                .sorted(Comparator.comparing(
                        Holder::value,
                        Comparator.comparingInt(PaintingVariant::area).thenComparing(PaintingVariant::width)
                ))
                .forEach(
                        canvasVariantEntry -> {
                            CustomData nbtComponent = CustomData.EMPTY
                                    .update(registryOps, CanvasEntity.VARIANT_MAP_CODEC, canvasVariantEntry)
                                    .getOrThrow()
                                    .update(nbt -> nbt.putString("id", "bwt:canvas"));
                            ItemStack itemStack = new ItemStack(CANVAS.get());
                            itemStack.set(DataComponents.ENTITY_DATA, nbtComponent);
                            event.insertAfter(new ItemStack(CANVAS.get()), itemStack, vis());
                        }
                );
    }
}
