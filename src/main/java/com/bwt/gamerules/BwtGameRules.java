package com.bwt.gamerules;

import net.minecraft.world.level.GameRules;

public class BwtGameRules {
    public static final GameRules.Key<GameRules.IntegerValue> LENS_BEAM_RANGE = GameRules.register(
            "lensBeamRange",
            GameRules.Category.MISC,
            GameRules.IntegerValue.create(128)
    );
}
