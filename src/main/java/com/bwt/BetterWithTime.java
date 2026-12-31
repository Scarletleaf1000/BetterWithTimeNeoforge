package com.bwt;

import com.bwt.block_entities.BwtBlockEntities;
import com.bwt.blocks.BwtBlocks;
import com.bwt.blocks.abstract_cooking_pot.AbstractCookingPotData;
import com.bwt.blocks.block_dispenser.BlockDispenserScreenHandler;
import com.bwt.blocks.blood_wood.BloodWoodBlocks;
import com.bwt.blocks.cauldron.CauldronScreenHandler;
import com.bwt.blocks.crucible.CrucibleScreenHandler;
import com.bwt.blocks.mech_hopper.MechHopperBlock;
import com.bwt.blocks.mech_hopper.MechHopperScreenHandler;
import com.bwt.blocks.mill_stone.MillStoneScreenHandler;
import com.bwt.blocks.pulley.PulleyScreenHandler;
import com.bwt.blocks.soul_forge.SoulForgeScreenHandler;
import com.bwt.blocks.turntable.CanRotateHelper;
import com.bwt.blocks.turntable.HorizontalBlockAttachmentHelper;
import com.bwt.blocks.turntable.RotationProcessHelper;
import com.bwt.blocks.turntable.VerticalBlockAttachmentHelper;
import com.bwt.entities.BwtEntities;
import com.bwt.items.BwtItems;
import com.bwt.loot.BwtLootModifiers;
import com.bwt.recipes.BwtRecipes;
import com.bwt.sounds.BwtSoundEvents;
import com.bwt.tags.BwtItemTags;
import com.bwt.utils.Id;
import com.bwt.utils.KilnBlockCookProgressSetter;
import com.bwt.utils.TrackedDataHandlers;
import com.bwt.utils.kiln_block_cook_overlay.KilnBlockCookingProgressPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(BetterWithTime.MOD_ID)
public class BetterWithTime {

	public static final String MOD_ID = "bwt";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final DeferredRegister<MenuType<?>> MENUS =
			DeferredRegister.create(BuiltInRegistries.MENU, MOD_ID);

	public static final DeferredHolder<MenuType<?>, MenuType<BlockDispenserScreenHandler>> BLOCK_DISPENSER_MENU =
			MENUS.register("block_dispenser", () -> new MenuType<>(BlockDispenserScreenHandler::new, FeatureFlags.VANILLA_SET));
	public static final DeferredHolder<MenuType<?>, MenuType<CauldronScreenHandler>> CAULDRON_MENU =
			MENUS.register("cauldron", () -> IMenuTypeExtension.create(
					(windowId, inv, buf) -> new CauldronScreenHandler(windowId, inv, AbstractCookingPotData.PACKET_CODEC.decode(buf))));
	public static final DeferredHolder<MenuType<?>, MenuType<CrucibleScreenHandler>> CRUCIBLE_MENU =
			MENUS.register("crucible", () -> IMenuTypeExtension.create(
					(windowId, inv, buf) -> new CrucibleScreenHandler(windowId, inv, AbstractCookingPotData.PACKET_CODEC.decode(buf))));
	public static final DeferredHolder<MenuType<?>, MenuType<MillStoneScreenHandler>> MILL_STONE_MENU =
			MENUS.register("mill_stone", () -> new MenuType<>(MillStoneScreenHandler::new, FeatureFlags.VANILLA_SET));
	public static final DeferredHolder<MenuType<?>, MenuType<MechHopperScreenHandler>> MECH_HOPPER_MENU =
			MENUS.register("mech_hopper", () -> new MenuType<>(MechHopperScreenHandler::new, FeatureFlags.VANILLA_SET));
	public static final DeferredHolder<MenuType<?>, MenuType<PulleyScreenHandler>> PULLEY_MENU =
			MENUS.register("pulley", () -> new MenuType<>(PulleyScreenHandler::new, FeatureFlags.VANILLA_SET));
	public static final DeferredHolder<MenuType<?>, MenuType<SoulForgeScreenHandler>> SOUL_FORGE_MENU =
			MENUS.register("soul_forge", () -> new MenuType<>(SoulForgeScreenHandler::new, FeatureFlags.VANILLA_SET));

	public BetterWithTime(IEventBus modEventBus, ModContainer modContainer) {
		BwtBlocks.BLOCKS.register(modEventBus);
		BwtBlocks.BLOCK_ITEMS.register(modEventBus);
		BwtItems.ITEMS.register(modEventBus);
		BwtEntities.register(modEventBus);
		BwtBlockEntities.BLOCK_ENTITY_TYPES.register(modEventBus);
		BwtRecipes.register(modEventBus);
		BwtSoundEvents.SOUND_EVENTS.register(modEventBus);
		TrackedDataHandlers.ENTITY_DATA_SERIALIZERS.register(modEventBus);
		BwtLootModifiers.LOOT_MODIFIERS.register(modEventBus);
		MENUS.register(modEventBus);

		modEventBus.addListener(this::commonSetup);
		modEventBus.addListener(this::registerPayloads);
		modEventBus.addListener(this::addPackFinders);
		modEventBus.addListener(this::buildCreativeTabs);
		modEventBus.addListener(this::registerCapabilities);
		NeoForge.EVENT_BUS.addListener(this::onToolModification);
		NeoForge.EVENT_BUS.addListener(this::onFuelBurnTime);
	}

	private void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(
				Capabilities.ItemHandler.BLOCK,
				BwtBlockEntities.BLOCK_DISPENSER.get(),
				(blockEntity, side) -> blockEntity.getItemHandler(side)
		);
		event.registerBlockEntity(
				Capabilities.ItemHandler.BLOCK,
				BwtBlockEntities.CAULDRON.get(),
				(blockEntity, side) -> blockEntity.getItemHandler(side)
		);
		event.registerBlockEntity(
				Capabilities.ItemHandler.BLOCK,
				BwtBlockEntities.CRUCIBLE.get(),
				(blockEntity, side) -> blockEntity.getItemHandler(side)
		);
		event.registerBlockEntity(
				Capabilities.ItemHandler.BLOCK,
				BwtBlockEntities.MILL_STONE.get(),
				(blockEntity, side) -> blockEntity.getItemHandler(side)
		);
		event.registerBlockEntity(
				Capabilities.ItemHandler.BLOCK,
				BwtBlockEntities.MECH_HOPPER.get(),
				(blockEntity, side) -> blockEntity.getItemHandler(side)
		);
		event.registerBlockEntity(
				Capabilities.ItemHandler.BLOCK,
				BwtBlockEntities.PULLEY.get(),
				(blockEntity, side) -> blockEntity.getItemHandler(side)
		);
	}

	private void commonSetup(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			// Composting
			ComposterBlock.COMPOSTABLES.put(BwtItems.HEMP_SEEDS.get(), 0.3F);
			ComposterBlock.COMPOSTABLES.put(BwtItems.HEMP.get(), 0.5F);

			// Blood wood block family and mini block lookups
			BloodWoodBlocks.commonSetup();
			BloodWoodBlocks.initializeMiniBlocks(
					BwtBlocks.sidingBlocks, BwtBlocks.mouldingBlocks, BwtBlocks.cornerBlocks,
					BwtBlocks.columnBlocks, BwtBlocks.pedestalBlocks, BwtBlocks.tableBlocks
			);

			// Block Dispenser Behaviors
			BwtBlocks.BLOCK_DISPENSER.get().registerItemDispenseBehaviors();
			BwtBlocks.BLOCK_DISPENSER.get().registerBehaviors();
			// Hopper filters
			MechHopperBlock.addDefaultFilters();
			// Turntable attached block handlers
			CanRotateHelper.registerDefaults();
			RotationProcessHelper.registerDefaults();
			HorizontalBlockAttachmentHelper.registerDefaults();
			VerticalBlockAttachmentHelper.registerDefaults();
		});
	}

	private void onFuelBurnTime(FurnaceFuelBurnTimeEvent event) {
		ItemStack stack = event.getItemStack();
		if (stack.is(Items.STICK)) event.setBurnTime(75);
		else if (stack.is(BwtItems.NETHERCOAL.get())) event.setBurnTime(3200);
		else if (stack.is(BwtItemTags.WOODEN_SIDING_BLOCKS)) event.setBurnTime(150);
		else if (stack.is(BwtItemTags.WOODEN_MOULDING_BLOCKS)) event.setBurnTime(75);
		else if (stack.is(BwtItemTags.WOODEN_CORNER_BLOCKS)) event.setBurnTime(38);
		else if (stack.is(BwtItemTags.WOODEN_COLUMN_BLOCKS)) event.setBurnTime(75);
		else if (stack.is(BwtItemTags.WOODEN_PEDESTAL_BLOCKS)) event.setBurnTime(300);
		else if (stack.is(BwtItemTags.WOODEN_TABLE_BLOCKS)) event.setBurnTime(150);
		else if (stack.is(BwtBlocks.AXLE.get().asItem())) event.setBurnTime(150);
		else if (stack.is(BwtBlocks.AXLE_POWER_SOURCE.get().asItem())) event.setBurnTime(150);
		else if (stack.is(BwtBlocks.BELLOWS.get().asItem())) event.setBurnTime(450);
		else if (stack.is(BwtBlocks.GEAR_BOX.get().asItem())) event.setBurnTime(600);
		else if (stack.is(BwtBlocks.REDSTONE_CLUTCH.get().asItem())) event.setBurnTime(600);
		else if (stack.is(BwtBlocks.GRATE.get().asItem())) event.setBurnTime(300);
		else if (stack.is(BwtBlocks.HOPPER.get().asItem())) event.setBurnTime(300);
		else if (stack.is(BwtBlocks.PLATFORM.get().asItem())) event.setBurnTime(375);
		else if (stack.is(BwtBlocks.PULLEY.get().asItem())) event.setBurnTime(600);
		else if (stack.is(BwtBlocks.SAW.get().asItem())) event.setBurnTime(300);
		else if (stack.is(BwtBlocks.SLATS.get().asItem())) event.setBurnTime(300);
		else if (stack.is(BwtItems.GEAR.get())) event.setBurnTime(18);
		else if (stack.is(BwtItems.SAW_DUST.get())) event.setBurnTime(150);
		else if (stack.is(BwtItems.SOUL_DUST.get())) event.setBurnTime(150);
	}

	private void onToolModification(BlockEvent.BlockToolModificationEvent event) {
		// Drop hemp seeds from tilled grass 1/30th of the time (reduced by hoe tier speed)
		if (!event.isSimulated()
				&& event.getState().is(Blocks.GRASS_BLOCK)
				&& event.getItemAbility().equals(net.neoforged.neoforge.common.ItemAbilities.HOE_TILL)
				&& event.getPlayer() != null) {
			int randBound = 30;
			if (event.getHeldItemStack().getItem() instanceof HoeItem hoeItem) {
				randBound -= Math.round(hoeItem.getTier().getSpeed());
			}
			if (event.getLevel().getRandom().nextInt(randBound) == 0) {
				if (event.getLevel() instanceof Level level) {
					Block.popResourceFromFace(
							level,
							event.getPos(),
							event.getContext().getClickedFace(),
							new ItemStack(BwtItems.HEMP_SEEDS.get())
					);
				}
			}
		}
		if (event.getItemAbility().equals(net.neoforged.neoforge.common.ItemAbilities.SHOVEL_FLATTEN)) {
			BlockState state = event.getState();
			if (state.is(BwtBlocks.GRASS_SLAB.get())
					|| state.is(BwtBlocks.DIRT_SLAB.get())
					|| state.is(BwtBlocks.MYCELIUM_SLAB.get())
					|| state.is(BwtBlocks.PODZOL_SLAB.get())) {
				event.setFinalState(BwtBlocks.DIRT_PATH_SLAB.get().defaultBlockState());
			}
		}
	}

	private void registerPayloads(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar registrar = event.registrar("1");
		registrar.playToClient(
				KilnBlockCookingProgressPayload.TYPE,
				KilnBlockCookingProgressPayload.STREAM_CODEC,
				(payload, context) -> {
					context.enqueueWork(() -> {
						if (Minecraft.getInstance().levelRenderer instanceof KilnBlockCookProgressSetter setter) {
							setter.betterWithTime$setKilnBlockCookingInfo(payload.blockPos(), payload.progress());
						}
					});
				}
		);
	}

	private void addPackFinders(AddPackFindersEvent event) {
		// Built-in resource packs. Adjust position/required flags as needed.
		event.addPackFinders(
				Id.of("resourcepacks/" + Id.PROGRAMMER_ART_PACK_ID.getPath()),
				net.minecraft.server.packs.PackType.CLIENT_RESOURCES,
				Component.literal("BWT Programmer Art"),
				net.minecraft.server.packs.repository.PackSource.BUILT_IN,
				false,
				net.minecraft.server.packs.repository.Pack.Position.TOP
		);
		event.addPackFinders(
				Id.of("resourcepacks/" + Id.LEGACY_SOUNDS_PACK_ID.getPath()),
				net.minecraft.server.packs.PackType.CLIENT_RESOURCES,
				Component.literal("Legacy Sounds Pack"),
				net.minecraft.server.packs.repository.PackSource.BUILT_IN,
				false,
				net.minecraft.server.packs.repository.Pack.Position.TOP
		);
	}

	private void buildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
		BwtBlocks.addToCreativeTabs(event);
		BwtItems.addToCreativeTabs(event);
	}
}
