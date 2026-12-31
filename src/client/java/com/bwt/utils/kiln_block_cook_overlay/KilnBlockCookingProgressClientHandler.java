package com.bwt.utils.kiln_block_cook_overlay;

import com.bwt.utils.KilnBlockCookProgressSetter;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * Client-side handler for the kiln block cooking progress payload.
 * Kept in the client sourceset so the common mod class never references client-only classes.
 */
public class KilnBlockCookingProgressClientHandler {
    public static void handle(KilnBlockCookingProgressPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (Minecraft.getInstance().levelRenderer instanceof KilnBlockCookProgressSetter setter) {
                setter.betterWithTime$setKilnBlockCookingInfo(payload.blockPos(), payload.progress());
            }
        });
    }
}
