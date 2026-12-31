package com.bwt.utils.kiln_block_cook_overlay;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class KilnBlockCookOverlay {
    public static void setKilnBlockCookingInfo(ServerLevel serverLevel, BlockPos pos, int progress) {
        PacketDistributor.sendToPlayersTrackingChunk(
              serverLevel,
              new ChunkPos(pos),
              new KilnBlockCookingProgressPayload(pos, progress)
        );
    }

    public static void setKilnBlockCookingInfo(Level level, BlockPos pos, int progress) {
        if (level instanceof ServerLevel serverLevel) {
            setKilnBlockCookingInfo(serverLevel, pos, progress);
        }
    }
}
