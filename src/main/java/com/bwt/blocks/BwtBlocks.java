package com.bwt.blocks;

import com.bwt.blocks.axles.AxleBlock;
import com.bwt.blocks.axles.AxlePowerSourceBlock;
import com.bwt.blocks.axles.CreativePowerSourceBlock;
import com.bwt.blocks.block_dispenser.BlockDispenserBlock;
import com.bwt.blocks.blood_wood.BloodWoodBlocks;
import com.bwt.blocks.cauldron.CauldronBlock;
import com.bwt.blocks.crucible.CrucibleBlock;
import com.bwt.blocks.detector.DetectorBlock;
import com.bwt.blocks.detector.DetectorLogicBlock;
import com.bwt.blocks.dirt_slab.DirtPathSlabBlock;
import com.bwt.blocks.dirt_slab.DirtSlabBlock;
import com.bwt.blocks.dirt_slab.GrassSlabBlock;
import com.bwt.blocks.dirt_slab.MyceliumSlabBlock;
import com.bwt.blocks.lens.LensBeamBlock;
import com.bwt.blocks.lens.LensBeamGlassBlock;
import com.bwt.blocks.lens.LensBlock;
import com.bwt.blocks.mech_hopper.MechHopperBlock;
import com.bwt.blocks.mill_stone.MillStoneBlock;
import com.bwt.blocks.mining_charge.MiningChargeBlock;
import com.bwt.blocks.pulley.PulleyBlock;
import com.bwt.blocks.soul_forge.SoulForgeBlock;
import com.bwt.blocks.turntable.TurntableBlock;
import com.bwt.blocks.unfired_pottery.*;
import com.bwt.utils.DyeUtils;
import com.bwt.utils.Id;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DetectorRailBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.PotDecorations;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.ArrayList;
import java.util.HashMap;

public class BwtBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Id.MOD_ID);
    public static final DeferredRegister.Items BLOCK_ITEMS = DeferredRegister.createItems(Id.MOD_ID);

    // Axles
    public static final DeferredBlock<AxleBlock> AXLE = BLOCKS.register("axle", () -> new AxleBlock(BlockBehaviour.Properties.of()
            .destroyTime(2F)
            .sound(SoundType.WOOD)
            .ignitedByLava()
            .forceSolidOn()
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> AXLE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(AXLE);
    public static final DeferredBlock<AxlePowerSourceBlock> AXLE_POWER_SOURCE = BLOCKS.register("axle_power_source", () -> new AxlePowerSourceBlock(BlockBehaviour.Properties.ofFullCopy(AXLE.get())));
    public static final DeferredBlock<CreativePowerSourceBlock> CREATIVE_POWER_SOURCE = BLOCKS.register("creative_power_source", () -> new CreativePowerSourceBlock(BlockBehaviour.Properties.of()
            .destroyTime(2F)
            .sound(SoundType.WOOD)
            .forceSolidOn()
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> CREATIVE_POWER_SOURCE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(CREATIVE_POWER_SOURCE);
    // Gearbox
    public static final DeferredBlock<Block> GEAR_BOX = BLOCKS.register("gear_box", () -> new GearBoxBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
            .destroyTime(2F)
    ));
    public static final DeferredItem<BlockItem> GEAR_BOX_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(GEAR_BOX);
    // Redstone Clutch
    public static final DeferredBlock<Block> REDSTONE_CLUTCH = BLOCKS.register("redstone_clutch", () -> new RedstoneClutchBlock(BlockBehaviour.Properties.ofFullCopy(GEAR_BOX.get())));
    public static final DeferredItem<BlockItem> REDSTONE_CLUTCH_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(REDSTONE_CLUTCH);
    // Hibachi
    public static final DeferredBlock<Block> HIBACHI = BLOCKS.register("hibachi", () -> new HibachiBlock(BlockBehaviour.Properties.of()
            .destroyTime(3.5f)
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
    ));
    public static final DeferredItem<BlockItem> HIBACHI_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(HIBACHI);
    // Light Block
    public static final DeferredBlock<Block> LIGHT_BLOCK = BLOCKS.register("light_block", () -> new LightBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
            .strength(0.4f)
            .lightLevel(state -> 15)
    ));
    public static final DeferredItem<BlockItem> LIGHT_BLOCK_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(LIGHT_BLOCK);
    // Block Dispenser
    public static final DeferredBlock<BlockDispenserBlock> BLOCK_DISPENSER = BLOCKS.register("block_dispenser", () -> new BlockDispenserBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DISPENSER)
            .destroyTime(3.5f)
    ));
    public static final DeferredItem<BlockItem> BLOCK_DISPENSER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(BLOCK_DISPENSER);
    // Cauldron / Stewing Pot
    public static final DeferredBlock<Block> CAULDRON = BLOCKS.register("cauldron", () -> new CauldronBlock(BlockBehaviour.Properties.of()
            .isRedstoneConductor((state, level, pos) -> false)
            .noOcclusion()
            .destroyTime(3.5f)
            .explosionResistance(10f)
            .sound(SoundType.METAL)
            .mapColor(MapColor.COLOR_BLACK)
            .requiresCorrectToolForDrops()
    ));
    public static final DeferredItem<BlockItem> CAULDRON_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(CAULDRON);
    // Obsidian pressure plate
    public static final DeferredBlock<Block> OBSIDIAN_PRESSURE_PLATE = BLOCKS.register("obsidian_pressure_plate", () -> new ObsidianPressurePlateBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STONE_PRESSURE_PLATE)
            .strength(50.0f, 1200.0f)
    ));
    public static final DeferredItem<BlockItem> OBSIDIAN_PRESSURE_PLATE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(OBSIDIAN_PRESSURE_PLATE);
    // Hemp crop (no item)
    public static final DeferredBlock<Block> HEMP_CROP = BLOCKS.register("hemp_crop_block", () -> new HempCropBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SUGAR_CANE)));
    // Detector Block
    public static final DeferredBlock<Block> DETECTOR = BLOCKS.register("detector_block", () -> new DetectorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DISPENSER)
            .destroyTime(3.5f)
    ));
    public static final DeferredItem<BlockItem> DETECTOR_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(DETECTOR);
    // Detector Logic (no item)
    public static final DeferredBlock<Block> DETECTOR_LOGIC = BLOCKS.register("detector_logic_block", () -> new DetectorLogicBlock(BlockBehaviour.Properties.of()
            .replaceable()
            .noCollission()
            .noLootTable()
            .pushReaction(PushReaction.DESTROY)
            .air()
    ));
    // Mill Stone
    public static final DeferredBlock<Block> MILL_STONE = BLOCKS.register("mill_stone", () -> new MillStoneBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DISPENSER)
            .destroyTime(3.5f)
    ));
    public static final DeferredItem<BlockItem> MILL_STONE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(MILL_STONE);
    // Companion Cube
    public static final DeferredBlock<Block> COMPANION_CUBE = BLOCKS.register("companion_cube", () -> new CompanionCubeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.WHITE_WOOL)
            .destroyTime(0.4f)
    ));
    public static final DeferredItem<BlockItem> COMPANION_CUBE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(COMPANION_CUBE);
    // Companion Slab
    public static final DeferredBlock<Block> COMPANION_SLAB = BLOCKS.register("companion_slab", () -> new CompanionSlabBlock(BlockBehaviour.Properties.ofFullCopy(COMPANION_CUBE.get())));
    public static final DeferredItem<BlockItem> COMPANION_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(COMPANION_SLAB);
    // Hand Crank
    public static final DeferredBlock<Block> HAND_CRANK = BLOCKS.register("hand_crank", () -> new HandCrankBlock(BlockBehaviour.Properties.of()
            .destroyTime(0.5f)
            .sound(SoundType.WOOD)
            .forceSolidOn()
            .noOcclusion()
            .isValidSpawn(Blocks::never)
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos) -> false)
            .requiresCorrectToolForDrops()
    ));
    public static final DeferredItem<BlockItem> HAND_CRANK_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(HAND_CRANK);
    // Anchor
    public static final DeferredBlock<Block> ANCHOR = BLOCKS.register("anchor", () -> new AnchorBlock(BlockBehaviour.Properties.of()
            .destroyTime(2f)
            .sound(SoundType.STONE)
            .noOcclusion()
            .forceSolidOn()
            .requiresCorrectToolForDrops()
    ));
    public static final DeferredItem<BlockItem> ANCHOR_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(ANCHOR);
    // Rope (no item, the item is standalone)
    public static final DeferredBlock<RopeBlock> ROPE = BLOCKS.register("rope", () -> new RopeBlock(BlockBehaviour.Properties.of()
            .destroyTime(0.5f)
            .sound(SoundType.GRASS)
            .pushReaction(PushReaction.DESTROY)
    ));
    // Stone Detector Rail
    public static final DeferredBlock<Block> STONE_DETECTOR_RAIL = BLOCKS.register("stone_detector_rail", () -> new DetectorRailBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DETECTOR_RAIL)));
    public static final DeferredItem<BlockItem> STONE_DETECTOR_RAIL_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(STONE_DETECTOR_RAIL);
    // Obsidian Detector Rail
    public static final DeferredBlock<Block> OBSIDIAN_DETECTOR_RAIL = BLOCKS.register("obsidian_detector_rail", () -> new DetectorRailBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DETECTOR_RAIL)
            .strength(25.0f, 1200.0f)
    ));
    public static final DeferredItem<BlockItem> OBSIDIAN_DETECTOR_RAIL_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(OBSIDIAN_DETECTOR_RAIL);
    // Bwt Hopper
    public static final DeferredBlock<Block> HOPPER = BLOCKS.register("hopper", () -> new MechHopperBlock(BlockBehaviour.Properties.of()
            .destroyTime(2f)
            .sound(SoundType.WOOD)
            .forceSolidOn()
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> HOPPER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(HOPPER);
    // Grate
    public static final DeferredBlock<Block> GRATE = BLOCKS.register("grate", () -> new IronBarsBlock(BlockBehaviour.Properties.of()
            .destroyTime(0.5f)
            .sound(SoundType.WOOD)
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> GRATE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(GRATE);
    // Slats
    public static final DeferredBlock<Block> SLATS = BLOCKS.register("slats", () -> new IronBarsBlock(BlockBehaviour.Properties.of()
            .strength(0.5f)
            .sound(SoundType.WOOD)
            .ignitedByLava()
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> SLATS_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SLATS);
    // Wicker
    public static final DeferredBlock<Block> WICKER_PANE = BLOCKS.register("wicker", () -> new IronBarsBlock(BlockBehaviour.Properties.of()
            .strength(0.5f)
            .sound(SoundType.GRASS)
            .ignitedByLava()
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> WICKER_PANE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(WICKER_PANE);
    // Saw
    public static final DeferredBlock<Block> SAW = BLOCKS.register("saw", () -> new SawBlock(BlockBehaviour.Properties.of()
            .destroyTime(2f)
            .ignitedByLava()
            .sound(SoundType.WOOD)
            .noOcclusion()
    ));
    public static final DeferredItem<BlockItem> SAW_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SAW);
    // Pulley
    public static final DeferredBlock<Block> PULLEY = BLOCKS.register("pulley", () -> new PulleyBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
            .destroyTime(2f)
            .mapColor(MapColor.TERRACOTTA_BROWN)
            .pushReaction(PushReaction.IGNORE)
    ));
    public static final DeferredItem<BlockItem> PULLEY_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(PULLEY);
    // Platform
    public static final DeferredBlock<Block> PLATFORM = BLOCKS.register("platform", () -> new PlatformBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
            .noOcclusion()
            .isValidSpawn(Blocks::never)
            .isRedstoneConductor((state, level, pos) -> false)
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos) -> false)
            .destroyTime(2f)
            .ignitedByLava()
    ));
    public static final DeferredItem<BlockItem> PLATFORM_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(PLATFORM);
    // Turntable
    public static final DeferredBlock<Block> TURNTABLE = BLOCKS.register("turntable", () -> new TurntableBlock(BlockBehaviour.Properties.of()
            .strength(2f)
            .sound(SoundType.STONE)
            .mapColor(Blocks.PISTON_HEAD.defaultMapColor())
    ));
    public static final DeferredItem<BlockItem> TURNTABLE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(TURNTABLE);
    // Stoked Fire (no item)
    public static final DeferredBlock<StokedFireBlock> STOKED_FIRE = BLOCKS.register("stoked_fire", () -> new StokedFireBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.FIRE)
            .replaceable()
            .noCollission()
            .instabreak()
            .lightLevel(state -> 15)
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.DESTROY)
    ));
    // Bellows
    public static final DeferredBlock<Block> BELLOWS = BLOCKS.register("bellows", () -> new BellowsBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredItem<BlockItem> BELLOWS_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(BELLOWS);
    // Unfired Pottery
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_DECORATED_POT_WITH_SHERDS = BLOCKS.register("unfired_decorated_pot_with_sherds", () -> new UnfiredDecoratedPotBlockWithSherds(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_DECORATED_POT_WITH_SHERDS_ITEM = BLOCK_ITEMS.register("unfired_decorated_pot_with_sherds", () -> new BlockItem(UNFIRED_DECORATED_POT_WITH_SHERDS.get(), new Item.Properties().component(DataComponents.POT_DECORATIONS, PotDecorations.EMPTY)));
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_DECORATED_POT = BLOCKS.register("unfired_decorated_pot", () -> new UnfiredDecoratedPotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_DECORATED_POT_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(UNFIRED_DECORATED_POT);
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_CRUCIBLE = BLOCKS.register("unfired_crucible", () -> new UnfiredCrucibleBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_CRUCIBLE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(UNFIRED_CRUCIBLE);
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_PLANTER = BLOCKS.register("unfired_planter", () -> new UnfiredPlanterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_PLANTER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(UNFIRED_PLANTER);
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_VASE = BLOCKS.register("unfired_vase", () -> new UnfiredVaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_VASE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(UNFIRED_VASE);
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_URN = BLOCKS.register("unfired_urn", () -> new UnfiredUrnBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_URN_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(UNFIRED_URN);
    public static final DeferredBlock<UnfiredPotteryBlock> UNFIRED_FLOWER_POT = BLOCKS.register("unfired_flower_pot", () -> new UnfiredFlowerPotBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> UNFIRED_FLOWER_POT_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(UNFIRED_FLOWER_POT);
    // Kiln (no item)
    public static final DeferredBlock<Block> KILN = BLOCKS.register("kiln", () -> new KilnBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)));
    // Crucible
    public static final DeferredBlock<Block> CRUCIBLE = BLOCKS.register("crucible", () -> new CrucibleBlock(BlockBehaviour.Properties.of()
            .isRedstoneConductor((state, level, pos) -> false)
            .noOcclusion()
            .destroyTime(0.6f)
            .explosionResistance(3f)
            .sound(SoundType.GLASS)
            .mapColor(MapColor.WOOL)
            .requiresCorrectToolForDrops()
    ));
    public static final DeferredItem<BlockItem> CRUCIBLE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(CRUCIBLE);
    // Planters
    public static final DeferredBlock<Block> PLANTER = BLOCKS.register("planter", () -> new PlanterBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA)
            .noOcclusion()
            .destroyTime(0.6f)
    ));
    public static final DeferredItem<BlockItem> PLANTER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(PLANTER);
    public static final DeferredBlock<Block> SOIL_PLANTER = BLOCKS.register("soil_planter", () -> new SoilPlanterBlock(BlockBehaviour.Properties.ofFullCopy(PLANTER.get())));
    public static final DeferredItem<BlockItem> SOIL_PLANTER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SOIL_PLANTER);
    public static final DeferredBlock<Block> SOUL_SAND_PLANTER = BLOCKS.register("soul_sand_planter", () -> new SoulSandPlanterBlock(BlockBehaviour.Properties.ofFullCopy(PLANTER.get())));
    public static final DeferredItem<BlockItem> SOUL_SAND_PLANTER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SOUL_SAND_PLANTER);
    public static final DeferredBlock<Block> GRASS_PLANTER = BLOCKS.register("grass_planter", () -> new GrassPlanterBlock(BlockBehaviour.Properties.ofFullCopy(PLANTER.get())));
    public static final DeferredItem<BlockItem> GRASS_PLANTER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(GRASS_PLANTER);
    // Urn
    public static final DeferredBlock<Block> URN = BLOCKS.register("urn", () -> new UrnBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TERRACOTTA)
            .noOcclusion()
            .isRedstoneConductor((state, level, pos) -> false)
            .isValidSpawn(Blocks::never)
            .destroyTime(2f)
    ));
    public static final DeferredItem<BlockItem> URN_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(URN);
    // SoulForge
    public static final DeferredBlock<Block> SOUL_FORGE = BLOCKS.register("soul_forge", () -> new SoulForgeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ANVIL)));
    public static final DeferredItem<BlockItem> SOUL_FORGE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SOUL_FORGE);
    // Buddy Block
    public static final DeferredBlock<Block> BUDDY = BLOCKS.register("buddy_block", () -> new BuddyBlock(BlockBehaviour.Properties.of()
            .destroyTime(3.5f)
            .sound(SoundType.STONE)
            .mapColor(MapColor.COLOR_LIGHT_GRAY)
            .requiresCorrectToolForDrops()
    ));
    public static final DeferredItem<BlockItem> BUDDY_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(BUDDY);
    // Aesthetic compacting blocks
    public static final DeferredBlock<Block> SOAP = BLOCKS.register("soap_block", () -> new SimpleFacingBlock(BlockBehaviour.Properties.of().destroyTime(2f).mapColor(MapColor.COLOR_PINK).sound(SoundType.SLIME_BLOCK)));
    public static final DeferredItem<BlockItem> SOAP_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SOAP);
    public static final DeferredBlock<Block> WICKER = BLOCKS.register("wicker_block", () -> new Block(BlockBehaviour.Properties.of().destroyTime(2f).ignitedByLava().mapColor(MapColor.PODZOL).sound(SoundType.GRASS)));
    public static final DeferredItem<BlockItem> WICKER_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(WICKER);
    public static final DeferredBlock<Block> DUNG = BLOCKS.register("dung_block", () -> new Block(BlockBehaviour.Properties.of().destroyTime(2f).mapColor(MapColor.COLOR_BROWN).sound(SoundType.HONEY_BLOCK)));
    public static final DeferredItem<BlockItem> DUNG_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(DUNG);
    public static final DeferredBlock<Block> PADDING = BLOCKS.register("padding_block", () -> new PaddingBlock(BlockBehaviour.Properties.of().destroyTime(2f).mapColor(MapColor.QUARTZ).sound(SoundType.WOOL)));
    public static final DeferredItem<BlockItem> PADDING_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(PADDING);
    public static final DeferredBlock<Block> ROPE_COIL = BLOCKS.register("rope_coil_block", () -> new Block(BlockBehaviour.Properties.of().destroyTime(1f).mapColor(MapColor.COLOR_BROWN).sound(SoundType.GRASS)));
    public static final DeferredItem<BlockItem> ROPE_COIL_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(ROPE_COIL);
    public static final DeferredBlock<Block> CONCENTRATED_HELLFIRE = BLOCKS.register("concentrated_hellfire_block", () -> new Block(BlockBehaviour.Properties.of().destroyTime(2f).requiresCorrectToolForDrops().mapColor(MapColor.FIRE).sound(SoundType.METAL)));
    public static final DeferredItem<BlockItem> CONCENTRATED_HELLFIRE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(CONCENTRATED_HELLFIRE);
    public static final DeferredBlock<Block> WICKER_SLAB = BLOCKS.register("wicker_slab", () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(WICKER.get())));
    public static final DeferredItem<BlockItem> WICKER_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(WICKER_SLAB);
    // Mining charge
    public static final DeferredBlock<MiningChargeBlock> MINING_CHARGE = BLOCKS.register("mining_charge", () -> new MiningChargeBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.COLOR_BROWN)
            .instabreak()
            .sound(SoundType.GRASS)
            .ignitedByLava()
            .isRedstoneConductor((state, level, pos) -> false)
    ));
    public static final DeferredItem<BlockItem> MINING_CHARGE_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(MINING_CHARGE);
    // Vine trap
    public static final DeferredBlock<Block> VINE_TRAP = BLOCKS.register("vine_trap", () -> new VineTrapBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)
            .isValidSpawn(Blocks::never)
            .noCollission()
    ));
    public static final DeferredItem<BlockItem> VINE_TRAP_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(VINE_TRAP);
    // Lens
    public static final DeferredBlock<LensBlock> LENS = BLOCKS.register("lens", () -> new LensBlock(BlockBehaviour.Properties.of()
            .destroyTime(3.5f)
            .sound(SoundType.METAL)
            .forceSolidOn()
            .pushReaction(PushReaction.BLOCK)
    ));
    public static final DeferredItem<BlockItem> LENS_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(LENS);
    public static final DeferredBlock<LensBeamBlock> LENS_BEAM = BLOCKS.register("lens_beam", () -> new LensBeamBlock(BlockBehaviour.Properties.of()
            .replaceable()
            .noCollission()
            .noLootTable()
            .pushReaction(PushReaction.DESTROY)
            .lightLevel(state -> state.getValue(LensBeamBlock.TERMINUS) ? 14 : 0)
            .emissiveRendering(((state, level, pos) -> state.getValue(LensBeamBlock.TERMINUS)))
    ));
    public static final DeferredBlock<LensBeamGlassBlock> LENS_BEAM_GLASS = BLOCKS.register("lens_beam_glass", () -> new LensBeamGlassBlock(
            Blocks.GLASS,
            BlockBehaviour.Properties
                    .ofFullCopy(Blocks.GLASS)
                    .lightLevel(state -> state.getValue(LensBeamBlock.TERMINUS) ? 14 : 0)
                    .emissiveRendering(((state, level, pos) -> state.getValue(LensBeamBlock.TERMINUS)))
    ));
    // Dirt slab family
    public static final DeferredBlock<Block> DIRT_SLAB = BLOCKS.register("dirt_slab", () -> new DirtSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT), Blocks.DIRT));
    public static final DeferredItem<BlockItem> DIRT_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(DIRT_SLAB);
    public static final DeferredBlock<Block> DIRT_PATH_SLAB = BLOCKS.register("dirt_path_slab", () -> new DirtPathSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT_PATH), Blocks.DIRT_PATH));
    public static final DeferredItem<BlockItem> DIRT_PATH_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(DIRT_PATH_SLAB);
    public static final DeferredBlock<Block> GRASS_SLAB = BLOCKS.register("grass_slab", () -> new GrassSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK), Blocks.GRASS_BLOCK));
    public static final DeferredItem<BlockItem> GRASS_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(GRASS_SLAB);
    public static final DeferredBlock<Block> MYCELIUM_SLAB = BLOCKS.register("mycelium_slab", () -> new MyceliumSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.MYCELIUM), Blocks.MYCELIUM));
    public static final DeferredItem<BlockItem> MYCELIUM_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(MYCELIUM_SLAB);
    public static final DeferredBlock<Block> PODZOL_SLAB = BLOCKS.register("podzol_slab", () -> new MyceliumSlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PODZOL), Blocks.PODZOL));
    public static final DeferredItem<BlockItem> PODZOL_SLAB_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(PODZOL_SLAB);
    // Nether Groth
    public static final DeferredBlock<Block> NETHER_GROTH = BLOCKS.register("nether_groth", () -> new NetherGrothBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.NETHER)
            .isRedstoneConductor((state, level, pos) -> false)
            .randomTicks()
            .strength(0.2f)
            .speedFactor(0.4F)
            .sound(SoundType.FUNGUS)
            .pushReaction(PushReaction.DESTROY)
            .speedFactor(0.8f)
    ));
    public static final DeferredItem<BlockItem> NETHER_GROTH_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(NETHER_GROTH);
    // Grothed Netherrack (no item)
    public static final DeferredBlock<Block> GROTHED_NETHERRACK = BLOCKS.register("grothed_netherrack", () -> new GrothedNetherrackBlock(BlockBehaviour.Properties.of()
            .mapColor(MapColor.NETHER)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(0.4F)
            .sound(SoundType.NETHERRACK)
    ));
    // Aqueduct
    public static final DeferredBlock<AqueductBlock> AQUEDUCT = BLOCKS.register("aqueduct", () -> new AqueductBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS)));
    public static final DeferredItem<BlockItem> AQUEDUCT_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(AQUEDUCT);
    // Screw pump
    public static final DeferredBlock<ScrewPumpBlock> SCREW_PUMP = BLOCKS.register("screw_pump", () -> new ScrewPumpBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)
            .destroyTime(2f)
            .explosionResistance(5f)
    ));
    public static final DeferredItem<BlockItem> SCREW_PUMP_ITEM = BLOCK_ITEMS.registerSimpleBlockItem(SCREW_PUMP);

    // Dynamically generated blocks. These are populated while the deferred entries are
    // constructed during the registry event, so only read them after registration.
    public static final ArrayList<SidingBlock> sidingBlocks = new ArrayList<>();
    public static final ArrayList<MouldingBlock> mouldingBlocks = new ArrayList<>();
    public static final ArrayList<CornerBlock> cornerBlocks = new ArrayList<>();
    public static final ArrayList<ColumnBlock> columnBlocks = new ArrayList<>();
    public static final ArrayList<PedestalBlock> pedestalBlocks = new ArrayList<>();
    public static final ArrayList<TableBlock> tableBlocks = new ArrayList<>();
    public static final HashMap<DyeColor, VaseBlock> vaseBlocks = new HashMap<>();
    public static final HashMap<DyeColor, SlabBlock> woolSlabBlocks = new HashMap<>();

    static {
        // Blood wood blocks register into BLOCKS/BLOCK_ITEMS when their class initializes.
        // Referencing the class here guarantees insertion order before the mini blocks.
        BloodWoodBlocks.LOG.getId();

        // Mini blocks (siding, moulding, corner, column, pedestal, table per material)
        MaterialInheritedBlock.registerMaterialBlocks(
                BLOCKS, BLOCK_ITEMS,
                sidingBlocks, mouldingBlocks, cornerBlocks,
                columnBlocks, pedestalBlocks, tableBlocks
        );
        // Vases per dye color
        VaseBlock.registerColors(BLOCKS, BLOCK_ITEMS, vaseBlocks);
        // Wool slabs per dye color
        DyeUtils.WOOL_COLORS.forEach((dyeColor, woolBlock) -> {
            DeferredBlock<SlabBlock> slab = BLOCKS.register(dyeColor.getName() + "_wool_slab", () -> {
                SlabBlock woolSlabBlock = new SlabBlock(BlockBehaviour.Properties.ofFullCopy(woolBlock));
                woolSlabBlocks.put(dyeColor, woolSlabBlock);
                return woolSlabBlock;
            });
            BLOCK_ITEMS.registerSimpleBlockItem(slab);
        });
    }

    private static CreativeModeTab.TabVisibility vis() {
        return CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;
    }

    private static void insertAfter(BuildCreativeModeTabContentsEvent event, net.minecraft.world.level.ItemLike anchor, net.minecraft.world.level.ItemLike... inserted) {
        ItemStack anchorStack = new ItemStack(anchor);
        for (net.minecraft.world.level.ItemLike item : inserted) {
            event.insertAfter(anchorStack, new ItemStack(item), vis());
        }
    }

    public static void addToCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            insertAfter(event, Items.NETHER_WART, NETHER_GROTH.get());
            insertAfter(event, Items.CHERRY_LOG, BloodWoodBlocks.LOG.get());
            insertAfter(event, Items.CHERRY_LEAVES, BloodWoodBlocks.LEAVES.get());
            insertAfter(event, Items.CHERRY_SAPLING, BloodWoodBlocks.SAPLING.get());
            insertAfter(event, Blocks.DIRT, DIRT_SLAB.get());
            insertAfter(event, Blocks.DIRT_PATH, DIRT_PATH_SLAB.get());
            insertAfter(event, Blocks.GRASS_BLOCK, GRASS_SLAB.get());
            insertAfter(event, Blocks.MYCELIUM, MYCELIUM_SLAB.get());
            insertAfter(event, Blocks.PODZOL, PODZOL_SLAB.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            DyeUtils.streamColorItemsSorted(vaseBlocks).map(vaseBlock -> vaseBlock.asItem().getDefaultInstance()).forEach(stack -> event.accept(stack, vis()));
            DyeUtils.streamColorItemsSorted(woolSlabBlocks).map(woolSlabBlock -> woolSlabBlock.asItem().getDefaultInstance()).forEach(stack -> event.accept(stack, vis()));
        }
        else if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            event.accept(AXLE_ITEM.get());
            event.accept(CREATIVE_POWER_SOURCE_ITEM.get());
            event.accept(GEAR_BOX_ITEM.get());
            event.accept(REDSTONE_CLUTCH_ITEM.get());
            event.accept(HIBACHI_ITEM.get());
            event.accept(LIGHT_BLOCK_ITEM.get());
            event.accept(BLOCK_DISPENSER_ITEM.get());
            event.accept(OBSIDIAN_PRESSURE_PLATE_ITEM.get());
            event.accept(DETECTOR_ITEM.get());
            event.accept(BUDDY_ITEM.get());
            event.accept(MILL_STONE_ITEM.get());
            event.accept(HAND_CRANK_ITEM.get());
            event.accept(STONE_DETECTOR_RAIL_ITEM.get());
            event.accept(OBSIDIAN_DETECTOR_RAIL_ITEM.get());
            event.accept(SAW_ITEM.get());
            event.accept(HOPPER_ITEM.get());
            event.accept(PULLEY_ITEM.get());
            event.accept(ANCHOR_ITEM.get());
            event.accept(PLATFORM_ITEM.get());
            event.accept(TURNTABLE_ITEM.get());
            event.accept(BELLOWS_ITEM.get());
            event.accept(CAULDRON_ITEM.get());
            event.accept(CRUCIBLE_ITEM.get());
            event.accept(SOUL_FORGE_ITEM.get());
            event.accept(LENS_ITEM.get());
            insertAfter(event, Items.TNT, MINING_CHARGE.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(CAULDRON_ITEM.get());
            event.accept(CRUCIBLE_ITEM.get());
            event.accept(PLANTER_ITEM.get());
            event.accept(SOIL_PLANTER_ITEM.get());
            event.accept(SOUL_SAND_PLANTER_ITEM.get());
            event.accept(GRASS_PLANTER_ITEM.get());
            event.accept(URN_ITEM.get());
            event.accept(UNFIRED_DECORATED_POT_ITEM.get());
            event.accept(UNFIRED_CRUCIBLE_ITEM.get());
            event.accept(UNFIRED_PLANTER_ITEM.get());
            event.accept(UNFIRED_VASE_ITEM.get());
            event.accept(UNFIRED_URN_ITEM.get());
            event.accept(UNFIRED_FLOWER_POT_ITEM.get());
            insertAfter(event, Items.CRAFTING_TABLE, SOUL_FORGE.get());
            insertAfter(event, Items.SCAFFOLDING, VINE_TRAP.get());
        }
        else if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            insertAfter(event, Items.CHERRY_BUTTON,
                    BloodWoodBlocks.LOG.get(),
                    BloodWoodBlocks.WOOD.get(),
                    BloodWoodBlocks.STRIPPED_LOG.get(),
                    BloodWoodBlocks.STRIPPED_WOOD.get(),
                    BloodWoodBlocks.PLANKS.get(),
                    BloodWoodBlocks.STAIRS.get(),
                    BloodWoodBlocks.SLAB.get(),
                    BloodWoodBlocks.FENCE.get(),
                    BloodWoodBlocks.FENCE_GATE.get(),
                    BloodWoodBlocks.DOOR.get(),
                    BloodWoodBlocks.TRAPDOOR.get(),
                    BloodWoodBlocks.PRESSURE_PLATE.get(),
                    BloodWoodBlocks.BUTTON.get()
            );
            for (int i = 0; i < sidingBlocks.size(); i++) {
                SidingBlock sidingBlock = sidingBlocks.get(i);
                MouldingBlock mouldingBlock = mouldingBlocks.get(i);
                CornerBlock cornerBlock = cornerBlocks.get(i);
                ColumnBlock columnBlock = columnBlocks.get(i);
                PedestalBlock pedestalBlock = pedestalBlocks.get(i);
                TableBlock tableBlock = tableBlocks.get(i);
                ItemStack fullBlockStack = new ItemStack(sidingBlock.fullBlock.asItem());
                if (event.getParentEntries().stream().anyMatch(stack -> stack.is(fullBlockStack.getItem()))) {
                    insertAfter(event, sidingBlock.fullBlock, sidingBlock, mouldingBlock, cornerBlock, columnBlock, pedestalBlock, tableBlock);
                }
            }
            event.accept(COMPANION_CUBE_ITEM.get());
            event.accept(COMPANION_SLAB_ITEM.get());
            event.accept(GRATE_ITEM.get());
            event.accept(SLATS_ITEM.get());
            event.accept(WICKER_PANE_ITEM.get());
            event.accept(WICKER_ITEM.get());
            event.accept(WICKER_SLAB_ITEM.get());
            event.accept(PLATFORM_ITEM.get());
            event.accept(SOAP_ITEM.get());
            event.accept(DUNG_ITEM.get());
            event.accept(PADDING_ITEM.get());
            event.accept(ROPE_COIL_ITEM.get());
            event.accept(CONCENTRATED_HELLFIRE_ITEM.get());
            event.accept(DIRT_SLAB_ITEM.get());
            event.accept(DIRT_PATH_SLAB_ITEM.get());
            event.accept(GRASS_SLAB_ITEM.get());
            event.accept(MYCELIUM_SLAB_ITEM.get());
            event.accept(PODZOL_SLAB_ITEM.get());
        }
    }
}
