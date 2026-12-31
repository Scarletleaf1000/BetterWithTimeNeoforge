package com.bwt;

import com.bwt.block_entities.BwtBlockEntities;
import com.bwt.blocks.BwtBlocks;
import com.bwt.blocks.blood_wood.BloodWoodBlocks;
import com.bwt.blocks.unfired_pottery.UnfiredDecoratedPotBlockEntity;
import com.bwt.entities.BwtEntities;
import com.bwt.items.BwtItems;
import com.bwt.models.*;
import com.bwt.screens.*;
import com.bwt.utils.Id;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.PaintingRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GrassColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@Mod(value = BetterWithTime.MOD_ID, dist = Dist.CLIENT)
public class BetterWithTimeClient {
	public static final ModelLayerLocation MODEL_WINDMILL_LAYER = new ModelLayerLocation(Id.of("windmill"), "main");
	public static final ModelLayerLocation MODEL_WATER_WHEEL_LAYER = new ModelLayerLocation(Id.of("water_wheel"), "main");
	public static final ModelLayerLocation MECH_HOPPER_FILL_LAYER = new ModelLayerLocation(Id.of("mech_hopper_fill"), "main");
	public static final ModelLayerLocation CAULDRON_FILL_LAYER = new ModelLayerLocation(Id.of("cauldron_fill"), "main");
	public static final ModelLayerLocation CRUCIBLE_FILL_LAYER = new ModelLayerLocation(Id.of("crucible_fill"), "main");

	public BetterWithTimeClient(IEventBus modBus) {
		modBus.addListener(this::registerRenderers);
		modBus.addListener(this::registerLayerDefinitions);
		modBus.addListener(this::registerMenuScreens);
		modBus.addListener(this::registerBlockColorHandlers);
		modBus.addListener(this::registerItemColorHandlers);
		modBus.addListener(this::registerClientExtensions);
		modBus.addListener(this::clientSetup);
	}

	private void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerBlockEntityRenderer(BwtBlockEntities.MECH_HOPPER.get(), MechHopperBlockEntityRenderer::new);
		event.registerBlockEntityRenderer(BwtBlockEntities.UNFIRED_DECORATED_POT.get(), UnfiredDecoratedPotBlockEntityRenderer::new);
		event.registerBlockEntityRenderer(BwtBlockEntities.CAULDRON.get(), ctx -> new CookingPotEntityRenderer(ctx, Id.of("textures/block/cauldron_stew.png")));
		event.registerBlockEntityRenderer(BwtBlockEntities.CRUCIBLE.get(), ctx -> new CookingPotEntityRenderer(ctx, Id.of("textures/block/crucible_fill.png")));
		event.registerEntityRenderer(BwtEntities.WINDMILL.get(), WindmillEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.WATER_WHEEL.get(), WaterWheelEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.MOVING_ROPE.get(), MovingRopeEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.BROADHEAD_ARROW.get(), BroadheadArrowEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.ROTTED_ARROW.get(), RottedArrowEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.DYNAMITE.get(), DynamiteEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.MINING_CHARGE.get(), MiningChargeEntityRenderer::new);
		event.registerEntityRenderer(BwtEntities.SOUL_URN_PROJECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(BwtEntities.CANVAS.get(), PaintingRenderer::new);
	}

	private void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(MODEL_WINDMILL_LAYER, WindmillEntityModel::getTexturedModelData);
		event.registerLayerDefinition(MODEL_WATER_WHEEL_LAYER, WaterWheelEntityModel::getTexturedModelData);
		event.registerLayerDefinition(MECH_HOPPER_FILL_LAYER, MechHopperFillModel::getTexturedModelData);
		event.registerLayerDefinition(CAULDRON_FILL_LAYER, CookingPotFillModel::getTexturedModelData);
		event.registerLayerDefinition(CRUCIBLE_FILL_LAYER, CookingPotFillModel::getTexturedModelData);
	}

	private void registerMenuScreens(RegisterMenuScreensEvent event) {
		event.register(BetterWithTime.BLOCK_DISPENSER_MENU.get(), BlockDispenserScreen::new);
		event.register(BetterWithTime.CAULDRON_MENU.get(), CauldronScreen::new);
		event.register(BetterWithTime.CRUCIBLE_MENU.get(), CrucibleScreen::new);
		event.register(BetterWithTime.MECH_HOPPER_MENU.get(), MechHopperScreen::new);
		event.register(BetterWithTime.MILL_STONE_MENU.get(), MillStoneScreen::new);
		event.register(BetterWithTime.PULLEY_MENU.get(), PulleyScreen::new);
		event.register(BetterWithTime.SOUL_FORGE_MENU.get(), SoulForgeScreen::new);
	}

	private void registerBlockColorHandlers(RegisterColorHandlersEvent.Block event) {
		event.register((state, view, pos, tintIndex) -> {
			if (view == null || pos == null) return GrassColor.getDefaultColor();
			return BiomeColors.getAverageGrassColor(view, pos);
		}, BwtBlocks.GRASS_PLANTER.get(), BwtBlocks.GRASS_SLAB.get());
	}

	private void registerItemColorHandlers(RegisterColorHandlersEvent.Item event) {
		event.register((stack, tintIndex) -> GrassColor.getDefaultColor(),
				BwtBlocks.GRASS_PLANTER.get().asItem(), BwtBlocks.GRASS_SLAB.get().asItem());
	}

	private void registerClientExtensions(RegisterClientExtensionsEvent event) {
		// Renders the unfired decorated pot item with its block entity, showing the sherds
		event.registerItem(new IClientItemExtensions() {
			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer() {
				return new BlockEntityWithoutLevelRenderer(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels()) {
					@Override
					public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
						UnfiredDecoratedPotBlockEntity renderEntity = new UnfiredDecoratedPotBlockEntity(BlockPos.ZERO, BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get().defaultBlockState());
						renderEntity.readFrom(stack);
						Minecraft.getInstance().getBlockEntityRenderDispatcher().renderItem(renderEntity, poseStack, buffer, packedLight, packedOverlay);
					}
				};
			}
		}, BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS_ITEM.get());
	}

	private void clientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.LIGHT_BLOCK.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.GRASS_PLANTER.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.LENS_BEAM_GLASS.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.HEMP_CROP.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.STONE_DETECTOR_RAIL.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.GRATE.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.SLATS.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.WICKER_PANE.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.PLATFORM.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.STOKED_FIRE.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.VINE_TRAP.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BloodWoodBlocks.SAPLING.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BloodWoodBlocks.POTTED_SAPLING.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BloodWoodBlocks.DOOR.get(), RenderType.cutout());
			ItemBlockRenderTypes.setRenderLayer(BloodWoodBlocks.TRAPDOOR.get(), RenderType.cutout());

			ItemBlockRenderTypes.setRenderLayer(BloodWoodBlocks.LEAVES.get(), RenderType.cutoutMipped());
			ItemBlockRenderTypes.setRenderLayer(BwtBlocks.GRASS_SLAB.get(), RenderType.cutoutMipped());

			ItemProperties.register(BwtItems.COMPOSITE_BOW.get(), Id.mc("pull"), (stack, world, entity, seed) -> {
				if (entity == null) {
					return 0.0F;
				}
				return entity.getMainHandItem() != stack ? 0.0F : (stack.getUseDuration(entity) - entity.getUseItemRemainingTicks()) / 20.0F;
			});
			ItemProperties.register(BwtItems.COMPOSITE_BOW.get(), Id.mc("pulling"), (stack, world, entity, seed) -> {
				if (entity == null) {
					return 0.0F;
				}
				return entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;
			});
		});
	}
}
