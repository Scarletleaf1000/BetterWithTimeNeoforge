package com.bwt.events;

import com.bwt.BetterWithTime;
import com.bwt.blocks.dirt_slab.DirtSlabBlock;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

import static net.minecraft.world.level.block.Block.dropResources;

@EventBusSubscriber(modid = BetterWithTime.MOD_ID)
public class DirtSlabEvents {
   @SubscribeEvent
   public static void beforeDirtSlabBreak(BlockEvent.BreakEvent event) {
      BlockState state = event.getState();

      if (!(event.getLevel() instanceof ServerLevel level)) {
         return;
      }

      if (!(state.getBlock() instanceof DirtSlabBlock)
            || !state.getValue(DirtSlabBlock.SNOWY)
            || event.getPlayer().isCreative()) {
         return;
      }

      if (!DirtSlabBlock.isPlayerLookingAtSnowLayer(event.getPlayer(), event.getPos())) {
         return;
      }

      level.setBlockAndUpdate(
            event.getPos(),
            state.setValue(DirtSlabBlock.SNOWY, false)
      );

      BlockState snowLayer = Blocks.SNOW.defaultBlockState();
      ItemStack tool = event.getPlayer().getMainHandItem();
      ItemStack toolCopy = tool.copy();

      tool.mineBlock(
            event.getPlayer().level(),
            snowLayer,
            event.getPos(),
            event.getPlayer()
      );

      dropResources(
            snowLayer,
            event.getPlayer().level(),
            event.getPos(),
            null,
            event.getPlayer(),
            toolCopy
      );

      event.setCanceled(true);
   }
}
