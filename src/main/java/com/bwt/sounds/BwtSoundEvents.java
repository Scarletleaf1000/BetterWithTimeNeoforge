package com.bwt.sounds;

import com.bwt.utils.Id;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BwtSoundEvents {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, Id.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> MECH_BANG = register("block.mech.bang");
    public static final DeferredHolder<SoundEvent, SoundEvent> MECH_EXPLODE = register("block.mech.explode");
    public static final DeferredHolder<SoundEvent, SoundEvent> MECH_CREAK = register("block.mech.creak");
    public static final DeferredHolder<SoundEvent, SoundEvent> ANCHOR_RETRACT = register("block.anchor.retract");
    public static final DeferredHolder<SoundEvent, SoundEvent> BELLOWS_COMPRESS = register("block.bellows.compress");
    public static final DeferredHolder<SoundEvent, SoundEvent> BELLOWS_DECOMPRESS = register("block.bellows.decompress");
    public static final DeferredHolder<SoundEvent, SoundEvent> COMPANION_CUBE_WHINE = register("block.companion_cube.whine");
    public static final DeferredHolder<SoundEvent, SoundEvent> COMPANION_CUBE_DEATH = register("block.companion_cube.death");
    public static final DeferredHolder<SoundEvent, SoundEvent> GEAR_BOX_ACTIVATE = register("block.gear_box.activate");
    public static final DeferredHolder<SoundEvent, SoundEvent> HAND_CRANK_CLICK = register("block.hand_crank.click");
    public static final DeferredHolder<SoundEvent, SoundEvent> HIBACHI_IGNITE = register("block.hibachi.ignite");
    public static final DeferredHolder<SoundEvent, SoundEvent> DETECTOR_CLICK = register("block.detector.click");
    public static final DeferredHolder<SoundEvent, SoundEvent> BUDDY_CLICK = register("block.buddy.click");
    public static final DeferredHolder<SoundEvent, SoundEvent> BLOOD_WOOD_MOAN = register("block.blood_wood_log.moan");
    public static final DeferredHolder<SoundEvent, SoundEvent> SOUL_CONVERSION = register("block.generic.soul_conversion");
    public static final DeferredHolder<SoundEvent, SoundEvent> MILL_STONE_GRIND = register("block.mill_stone.grind");
    public static final DeferredHolder<SoundEvent, SoundEvent> MILL_STONE_IDLE = register("block.mill_stone.idle");
    public static final DeferredHolder<SoundEvent, SoundEvent> MILL_STONE_INVALID = register("block.mill_stone.invalid");
    public static final DeferredHolder<SoundEvent, SoundEvent> TURNTABLE_SETTING_CLICK = register("block.turntable.setting_click");
    public static final DeferredHolder<SoundEvent, SoundEvent> TURNTABLE_TURNING_CLICK = register("block.turntable.turning_click");
    public static final DeferredHolder<SoundEvent, SoundEvent> SAW_INITIALIZE = register("block.saw.init");
    public static final DeferredHolder<SoundEvent, SoundEvent> SAW_CUT = register("block.saw.cut");
    public static final DeferredHolder<SoundEvent, SoundEvent> SAW_DEPOWERED = register("block.saw.depowered");
    public static final DeferredHolder<SoundEvent, SoundEvent> WOLF_DUNG_PRODUCTION = register("entity.wolf.dung.production");
    public static final DeferredHolder<SoundEvent, SoundEvent> WOLF_DUNG_EFFORT = register("entity.wolf.dung.effort");
    public static final DeferredHolder<SoundEvent, SoundEvent> DYNAMITE_THROW = register("entity.dynamite.throw");
    public static final DeferredHolder<SoundEvent, SoundEvent> SOUL_URN_THROW = register("entity.soul_urn.throw");
    public static final DeferredHolder<SoundEvent, SoundEvent> DYNAMITE_IGNITE = register("entity.dynamite.ignite");
    public static final DeferredHolder<SoundEvent, SoundEvent> MINING_CHARGE_PRIME = register("entity.mining_charge.prime");

    protected static DeferredHolder<SoundEvent, SoundEvent> register(String id) {
        return SOUND_EVENTS.register(id, () -> SoundEvent.createVariableRangeEvent(Id.of(id)));
    }
}
