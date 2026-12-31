package com.bwt.generation;

import com.bwt.blocks.BwtBlocks;
import com.bwt.blocks.MaterialInheritedBlock;
import com.bwt.entities.BwtEntities;
import com.bwt.gamerules.BwtGameRules;
import com.bwt.items.BwtItems;
import com.bwt.sounds.BwtSoundEvents;
import com.bwt.tags.BwtFluidTags;
import com.bwt.tags.BwtItemTags;
import com.bwt.utils.DyeUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import org.apache.commons.lang3.StringUtils;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class LangGenerator extends FabricLanguageProvider {
    public LangGenerator(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        addSubtitles(translationBuilder);
        addTagNames(translationBuilder);
        addEmiNames(translationBuilder);
        addCanvasDetails(translationBuilder);

        translationBuilder.add("death.attack.bwt.saw", "%1$s was sawed in half");
        translationBuilder.add(BwtGameRules.LENS_BEAM_RANGE.getDescriptionId(), "Lens Beam Range");
        translationBuilder.add(BwtGameRules.LENS_BEAM_RANGE.getDescriptionId() + ".description", "Impacts performance!");
        translationBuilder.add("container.bwt.soul_forge", "Soul Forge");
        BwtBlocks.sidingBlocks.forEach(block -> addMaterialBlockName(translationBuilder, block, "siding"));
        BwtBlocks.mouldingBlocks.forEach(block -> addMaterialBlockName(translationBuilder, block, "moulding"));
        BwtBlocks.cornerBlocks.forEach(block -> addMaterialBlockName(translationBuilder, block, "corner"));
        BwtBlocks.columnBlocks.forEach(block -> addMaterialBlockName(translationBuilder, block, "column"));
        BwtBlocks.pedestalBlocks.forEach(block -> addMaterialBlockName(translationBuilder, block, "pedestal"));
        BwtBlocks.tableBlocks.forEach(block -> addMaterialBlockName(translationBuilder, block, "table"));
        translationBuilder.add(BwtBlocks.AQUEDUCT.get(), "Aqueduct");
        translationBuilder.add(BwtBlocks.CREATIVE_POWER_SOURCE.get(), "Creative Power Source");
        translationBuilder.add(BwtBlocks.HOPPER.get(), "Mechanical Hopper");
        translationBuilder.add(BloodWoodBlocks.LOG.get(), "Blood Wood Log");
        translationBuilder.add(BloodWoodBlocks.STRIPPED_LOG.get(), "Stripped Blood Wood Log");
        translationBuilder.add(BloodWoodBlocks.WOOD.get(), "Blood Wood");
        translationBuilder.add(BloodWoodBlocks.STRIPPED_WOOD.get(), "Stripped Blood Wood");
        translationBuilder.add(BloodWoodBlocks.LEAVES.get(), "Blood Wood Leaves");
        translationBuilder.add(BloodWoodBlocks.SAPLING.get(), "Blood Wood Sapling");
        translationBuilder.add(BloodWoodBlocks.PLANKS.get(), "Blood Wood Planks");
        translationBuilder.add(BloodWoodBlocks.BUTTON.get(), "Blood Wood Button");
        translationBuilder.add(BloodWoodBlocks.FENCE.get(), "Blood Wood Fence");
        translationBuilder.add(BloodWoodBlocks.FENCE_GATE.get(), "Blood Wood Fence Gate");
        translationBuilder.add(BloodWoodBlocks.PRESSURE_PLATE.get(), "Blood Wood Pressure Plate");
        translationBuilder.add(BloodWoodBlocks.SLAB.get(), "Blood Wood Slab");
        translationBuilder.add(BloodWoodBlocks.STAIRS.get(), "Blood Wood Stairs");
        translationBuilder.add(BloodWoodBlocks.DOOR.get(), "Blood Wood Door");
        translationBuilder.add(BloodWoodBlocks.TRAPDOOR.get(), "Blood Wood Trapdoor");
        translationBuilder.add(BwtBlocks.UNFIRED_DECORATED_POT.get(), "Unfired Decorated Pot");
        translationBuilder.add(BwtBlocks.UNFIRED_DECORATED_POT_WITH_SHERDS.get(), "Unfired Decorated Pot");
        translationBuilder.add(BwtBlocks.UNFIRED_CRUCIBLE.get(), "Unfired Crucible");
        translationBuilder.add(BwtBlocks.UNFIRED_PLANTER.get(), "Unfired Planter");
        translationBuilder.add(BwtBlocks.UNFIRED_VASE.get(), "Unfired Vase");
        translationBuilder.add(BwtBlocks.UNFIRED_URN.get(), "Unfired Urn");
        translationBuilder.add(BwtBlocks.UNFIRED_FLOWER_POT.get(), "Unfired Flower Pot");
        translationBuilder.add(BwtBlocks.WICKER.get(), "Wicker Block");
        translationBuilder.add(BwtBlocks.WICKER_SLAB.get()    , "Wicker Slab");
        translationBuilder.add(BwtBlocks.ROPE_COIL.get(), "Rope Block");
        translationBuilder.add(BwtBlocks.PADDING.get(), "Padding Block");
        translationBuilder.add(BwtBlocks.DUNG.get(), "Dung Block");
        translationBuilder.add(BwtBlocks.CONCENTRATED_HELLFIRE.get(), "Concentrated Hellfire Block");
        translationBuilder.add(BwtBlocks.SOAP.get(), "Soap Block");
        BwtBlocks.vaseBlocks.entrySet().stream().sorted(DyeUtils.COMPARE_DYE_COLOR_ENTRY).forEach(entry -> translationBuilder.add(entry.getValue(), nameKeyToTitleCase(entry.getKey().getName() + "_vase")));
        BwtBlocks.woolSlabBlocks.entrySet().stream().sorted(DyeUtils.COMPARE_DYE_COLOR_ENTRY).forEach(entry -> translationBuilder.add(entry.getValue(), nameKeyToTitleCase(entry.getKey().getName() + "_wool_slab")));
        translationBuilder.add(BwtBlocks.SOIL_PLANTER.get(), "Soil Planter");
        translationBuilder.add(BwtBlocks.SOUL_SAND_PLANTER.get(), "Soul Sand Planter");
        translationBuilder.add(BwtBlocks.STOKED_FIRE.get(), "Stoked Fire");
        translationBuilder.add(BwtBlocks.GRASS_PLANTER.get(), "Grass Planter");
        translationBuilder.add(BwtBlocks.STONE_DETECTOR_RAIL.get(), "Stone Detector Rail");
        translationBuilder.add(BwtBlocks.OBSIDIAN_DETECTOR_RAIL.get(), "Obsidian Detector Rail");
        translationBuilder.add(BwtBlocks.SOUL_FORGE.get(), "Soul Forge");
        translationBuilder.add(BwtBlocks.VINE_TRAP.get(), "Vine Trap");
        translationBuilder.add(BwtBlocks.GRASS_SLAB.get(), "Grass Slab");
        translationBuilder.add(BwtBlocks.DIRT_SLAB.get(), "Dirt Slab");
        translationBuilder.add(BwtBlocks.MYCELIUM_SLAB.get(), "Mycelium Slab");
        translationBuilder.add(BwtBlocks.PODZOL_SLAB.get(), "Podzol Slab");
        translationBuilder.add(BwtBlocks.DIRT_PATH_SLAB.get(), "Dirt Path Slab");
        translationBuilder.add(BwtBlocks.NETHER_GROTH.get(), "Nether Groth Spores");
        translationBuilder.add(BwtBlocks.GROTHED_NETHERRACK.get(), "Grothed Netherrack");
        translationBuilder.add(BwtBlocks.REDSTONE_CLUTCH.get(), "Redstone Clutch");
        translationBuilder.add(BwtItems.RAW_EGG.get(), "Raw Egg");
        translationBuilder.add(BwtItems.FRIED_EGG.get(), "Fried Egg");
        translationBuilder.add(BwtItems.POACHED_EGG.get(), "Poached Egg");
        translationBuilder.add(BwtItems.SCREW.get(), "Screw");
        translationBuilder.add(BwtItems.BREEDING_HARNESS.get(), "Breeding Harness");
        translationBuilder.add(BwtItems.NETHERITE_MATTOCK.get(), "Netherite Mattock");
        translationBuilder.add(BwtItems.NETHERITE_BATTLE_AXE.get(), "Netherite Battle Axe");
        translationBuilder.add(BwtItems.CANVAS.get(), "Canvas");

        translationBuilder.add(BwtEntities.BROADHEAD_ARROW.get(), "Broadhead Arrow");
        translationBuilder.add(BwtEntities.DYNAMITE.get(), "Dynamite");
        translationBuilder.add(BwtEntities.MINING_CHARGE.get(), "Mining Charge");
        translationBuilder.add(BwtEntities.MOVING_ROPE.get(), "Moving Rope");
        translationBuilder.add(BwtEntities.ROTTED_ARROW.get(), "Rotted Arrow");
        translationBuilder.add(BwtEntities.WATER_WHEEL.get(), "Water Wheel");
        translationBuilder.add(BwtEntities.WINDMILL.get(), "Windmill");
        translationBuilder.add(BwtEntities.CANVAS.get(), "Canvas");

        // Load an existing language file.
        try {
            Path existingFilePath = dataOutput.getModContainer().findPath("assets/bwt/lang/en_us.existing.json").get();
            translationBuilder.add(existingFilePath);
        } catch (Exception e) {
            throw new RuntimeException("Failed to add existing language file!", e);
        }
    }

    protected void addCanvasDetails(TranslationBuilder translationBuilder) {
        translationBuilder.add("canvas.random", "Random variant");
        translationBuilder.add("canvas.dimensions", "%sx%s");
        translationBuilder.add("canvas.bwt.wanderer.title", "Wanderer");
        translationBuilder.add("canvas.bwt.wanderer.author", "Stohun");
        translationBuilder.add("canvas.bwt.gifts.title", "Gifts");
        translationBuilder.add("canvas.bwt.gifts.author", "Stohun");
        translationBuilder.add("canvas.bwt.windmill.title", "Windmill");
        translationBuilder.add("canvas.bwt.windmill.author", "Stohun");
        translationBuilder.add("canvas.bwt.minefield.title", "Minefield");
        translationBuilder.add("canvas.bwt.minefield.author", "Stohun");
    }

    protected void addTagNames(TranslationBuilder translationBuilder) {
        addTagName(BwtItemTags.SIDING_BLOCKS, "Siding Blocks", translationBuilder);
        addTagName(BwtItemTags.WOODEN_SIDING_BLOCKS, "Wooden Siding Blocks", translationBuilder);
        addTagName(BwtItemTags.MOULDING_BLOCKS, "Moulding Blocks", translationBuilder);
        addTagName(BwtItemTags.WOODEN_MOULDING_BLOCKS, "Wooden Moulding Blocks", translationBuilder);
        addTagName(BwtItemTags.CORNER_BLOCKS, "Corner Blocks", translationBuilder);
        addTagName(BwtItemTags.COLUMN_BLOCKS, "Column Blocks", translationBuilder);
        addTagName(BwtItemTags.PEDESTAL_BLOCKS, "Pedestal Blocks", translationBuilder);
        addTagName(BwtItemTags.TABLE_BLOCKS, "Table Blocks", translationBuilder);
        addTagName(BwtItemTags.WOODEN_COLUMN_BLOCKS, "Wooden Column Blocks", translationBuilder);
        addTagName(BwtItemTags.WOODEN_PEDESTAL_BLOCKS, "Wooden Pedestal Blocks", translationBuilder);
        addTagName(BwtItemTags.WOODEN_TABLE_BLOCKS, "Wooden Table Blocks", translationBuilder);
        addTagName(BwtItemTags.VASES, "Vases", translationBuilder);
        addTagName(BwtItemTags.WOOL_SLABS, "Wool Slabs", translationBuilder);
        addTagName(BwtItemTags.WOODEN_CORNER_BLOCKS, "Wooden Corner Blocks", translationBuilder);
        addTagName(BwtItemTags.PASSES_WICKER_FILTER, "Passes Wicker Filter", translationBuilder);
        addTagName(BwtItemTags.PASSES_GRATE_FILTER, "Passes Grate Filter", translationBuilder);
        addTagName(BwtItemTags.PASSES_SLATS_FILTER, "Passes Slats Filter", translationBuilder);
        addTagName(BwtItemTags.PASSES_TRAPDOOR_FILTER, "Passes Trapdoor Filter", translationBuilder);
        addTagName(BwtItemTags.PASSES_IRON_BARS_FILTER, "Passes Iron Bars Filter", translationBuilder);
        addTagName(BwtItemTags.PASSES_LADDER_FILTER, "Passes Ladder Filter", translationBuilder);
        addTagName(BwtItemTags.STOKED_EXPLOSIVES, "Stoked Explosives", translationBuilder);
        addTagName(BwtItemTags.SAW_DUSTS, "Saw Dusts", translationBuilder);
        addTagName(BwtItemTags.MINING_CHARGE_IMMUNE, "Mining Charge Immune", translationBuilder);
        addTagName(BwtItemTags.BLOOD_WOOD_LOGS, "Blood Wood Logs", translationBuilder);
        addTagName(BwtItemTags.NETHER_GROTH_CAN_EAT, "Nether Groth Can Eat", translationBuilder);
        addTagName(BwtFluidTags.AQUEDUCT_FLUIDS, "Aqueduct Fluids", translationBuilder);
    }

    protected void addEmiNames(TranslationBuilder translationBuilder) {
        addEmiCategory("crucible", "Crucible", translationBuilder);
        addEmiCategory("stoked_crucible", "Stoked Crucible", translationBuilder);
        addEmiCategory("stoked_crucible_reclaim", "Stoked Crucible: Reclaim", translationBuilder);
        addEmiCategory("cauldron", "Cauldron", translationBuilder);
        addEmiCategory("stoked_cauldron", "Stoked Cauldron", translationBuilder);
        addEmiCategory("mill_stone", "Mill Stone", translationBuilder);
        addEmiCategory("saw", "Saw", translationBuilder);
        addEmiCategory("soul_forge", "Soul Forge", translationBuilder);
        addEmiCategory("turntable", "Turntable", translationBuilder);
        addEmiCategory("kiln", "Kiln", translationBuilder);
        addEmiCategory("hopper_souls", "Hopper: Soul Extraction", translationBuilder);
        addEmiCategory("hopper_filtering", "Hopper: Filter", translationBuilder);
        translationBuilder.add("emi.tooltip.bwt.hopper_souls_power", "Mechanical Power to the Hopper is advised.");
    }

    protected void addEmiCategory(String key, String name, TranslationBuilder translationBuilder) {
        translationBuilder.add("emi.category.bwt." + key, name);
    }

    protected void addSubtitles(TranslationBuilder translationBuilder) {
        addSubtitle(BwtSoundEvents.MECH_BANG.get(), "Mechanical device operates", translationBuilder);
        addSubtitle(BwtSoundEvents.MECH_EXPLODE.get(), "Mechanical device explodes", translationBuilder);
        addSubtitle(BwtSoundEvents.MECH_CREAK.get(), "Mechanical device creaks", translationBuilder);
        addSubtitle(BwtSoundEvents.ANCHOR_RETRACT.get(), "Anchor retracts rope", translationBuilder);
        addSubtitle(BwtSoundEvents.BELLOWS_COMPRESS.get(), "Bellows compresses", translationBuilder);
        addSubtitle(BwtSoundEvents.BELLOWS_DECOMPRESS.get(), "Bellows decompresses", translationBuilder);
        addSubtitle(BwtSoundEvents.COMPANION_CUBE_DEATH.get(), "Companion cube dies. You monster.", translationBuilder);
        addSubtitle(BwtSoundEvents.COMPANION_CUBE_WHINE.get(), "Companion cube whines", translationBuilder);
        addSubtitle(BwtSoundEvents.GEAR_BOX_ACTIVATE.get(), "Gear box activates", translationBuilder);
        addSubtitle(BwtSoundEvents.HAND_CRANK_CLICK.get(), "Hand crank activates", translationBuilder);
        addSubtitle(BwtSoundEvents.HIBACHI_IGNITE.get(), "Hibachi ignites", translationBuilder);
        addSubtitle(BwtSoundEvents.DETECTOR_CLICK.get(), "Detector block toggles", translationBuilder);
        addSubtitle(BwtSoundEvents.BUDDY_CLICK.get(), "Buddy block toggles", translationBuilder);
        addSubtitle(BwtSoundEvents.BLOOD_WOOD_MOAN.get(), "Blood wood moans", translationBuilder);
        addSubtitle(BwtSoundEvents.SOUL_CONVERSION.get(), "Souls transmogrify", translationBuilder);
        addSubtitle(BwtSoundEvents.MILL_STONE_GRIND.get(), "Mill stone grinds", translationBuilder);
        addSubtitle(BwtSoundEvents.MILL_STONE_IDLE.get(), "Mill stone rubbing", translationBuilder);
        addSubtitle(BwtSoundEvents.MILL_STONE_INVALID.get(), "Mill stone screeches", translationBuilder);
        addSubtitle(BwtSoundEvents.TURNTABLE_SETTING_CLICK.get(), "Turntable setting changes", translationBuilder);
        addSubtitle(BwtSoundEvents.TURNTABLE_TURNING_CLICK.get(), "Turntable rotates", translationBuilder);
        addSubtitle(BwtSoundEvents.SAW_CUT.get(), "Saw cuts", translationBuilder);
        addSubtitle(BwtSoundEvents.SAW_DEPOWERED.get(), "Saw slows down", translationBuilder);
        addSubtitle(BwtSoundEvents.SAW_INITIALIZE.get(), "Saw powers up", translationBuilder);
        addSubtitle(BwtSoundEvents.WOLF_DUNG_PRODUCTION.get(), "Wolf produces dung", translationBuilder);
        addSubtitle(BwtSoundEvents.WOLF_DUNG_EFFORT.get(), "Wolf growls", translationBuilder);
        addSubtitle(BwtSoundEvents.DYNAMITE_THROW.get(), "Dynamite thrown", translationBuilder);
        addSubtitle(BwtSoundEvents.DYNAMITE_IGNITE.get(), "Dynamite ignited", translationBuilder);
        addSubtitle(BwtSoundEvents.MINING_CHARGE_PRIME.get(), "Mining charge primed", translationBuilder);
        addSubtitle(BwtSoundEvents.SOUL_URN_THROW.get(), "Soul Urn thrown", translationBuilder);
    }

    protected void addSubtitle(SoundEvent soundEvent, String value, TranslationBuilder translationBuilder) {
        translationBuilder.add(soundEvent.getLocation().withPrefix("subtitles."), value);
    }

    protected void addTagName(TagKey<?> tagKey, String value, TranslationBuilder translationBuilder) {
        translationBuilder.add(tagKey, value);
    }

    protected void addMaterialBlockName(TranslationBuilder translationBuilder, MaterialInheritedBlock materialInheritedBlock, String suffix) {
        translationBuilder.add(materialInheritedBlock, nameKeyToTitleCase(materialInheritedBlock.fullBlock.getDescriptionId().replaceFirst("_planks", "") + "_" + suffix));
    }

    public static String nameKeyToTitleCase(String snakeString) {
        String[] split = snakeString.split("\\.");
        snakeString = split[split.length - 1];
        return Arrays.stream(snakeString.split("_")).map(StringUtils::capitalize).collect(Collectors.joining(" "));
    }
}
