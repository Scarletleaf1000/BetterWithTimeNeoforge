package com.bwt.blocks.cauldron;

import com.bwt.block_entities.BwtBlockEntities;
import com.bwt.blocks.abstract_cooking_pot.AbstractCookingPotBlockEntity;
import com.bwt.blocks.abstract_cooking_pot.AbstractCookingPotData;
import com.bwt.recipes.BwtRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;

public class CauldronBlockEntity extends AbstractCookingPotBlockEntity {
    public CauldronBlockEntity(BlockPos pos, BlockState state) {
        super(BwtBlockEntities.CAULDRON.get(), BwtRecipes.CAULDRON_RECIPE_TYPE.get(), BwtRecipes.STOKED_CAULDRON_RECIPE_TYPE.get(), pos, state);
    }

    @Override
    public AbstractContainerMenu createMenu(int syncId, net.minecraft.world.entity.player.Inventory playerInventory, Player player) {
        return new CauldronScreenHandler(syncId, playerInventory, this.inventory, propertyDelegate, new AbstractCookingPotData(this.isStoked));
    }
}
