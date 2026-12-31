package com.bwt.blocks.abstract_cooking_pot;

import com.bwt.items.BwtItems;
import com.bwt.recipes.cooking_pots.AbstractCookingPotRecipe;
import com.bwt.recipes.cooking_pots.AbstractCookingPotRecipeType;
import com.bwt.recipes.IngredientWithCount;
import com.bwt.recipes.cooking_pots.CookingPotRecipeInput;
import com.bwt.tags.BwtItemTags;
import com.bwt.utils.BlockPosAndState;
import com.bwt.utils.FireDataCluster;
import com.bwt.utils.InventoryUtils;
import com.bwt.utils.OrderedRecipeMatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.wrapper.InvWrapper;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class AbstractCookingPotBlockEntity extends BlockEntity implements MenuProvider, Container {
    protected static final int INVENTORY_SIZE = 27;

    // "Time" is used loosely here, since the rate of change is affected by the amount of fire surrounding the pot
    public static final int timeToCompleteCook = 150 * ( FireDataCluster.primaryFireFactor + ( FireDataCluster.secondaryFireFactor * 8 ) );
    public static final int stackSizeToDrop = 8;
    public int slotsOccupied;

    protected int cookProgressTime;
    protected boolean isStoked;

    public final AbstractCookingPotBlockEntity.Inventory inventory = new AbstractCookingPotBlockEntity.Inventory(INVENTORY_SIZE);
    protected final IItemHandler itemHandler = new InvWrapper(inventory);

    public IItemHandler getItemHandler(@Nullable Direction side) {
        return itemHandler;
    }

    public final AbstractCookingPotRecipeType<? extends AbstractCookingPotRecipe> unstokedRecipeType;
    public final AbstractCookingPotRecipeType<? extends AbstractCookingPotRecipe> stokedRecipeType;

    protected final ContainerData propertyDelegate = new ContainerData() {
        @Override
        public int get(int index) {
            if (index == 0) {
                return AbstractCookingPotBlockEntity.this.cookProgressTime;
            }
            return 0;
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) {
                AbstractCookingPotBlockEntity.this.cookProgressTime = value;
            }
        }

        @Override
        public int getCount() {
            return 1;
        }
    };

    public AbstractCookingPotBlockEntity(
            BlockEntityType<? extends AbstractCookingPotBlockEntity> blockEntityType,
            AbstractCookingPotRecipeType<? extends AbstractCookingPotRecipe> unstokedRecipeType,
            AbstractCookingPotRecipeType<? extends AbstractCookingPotRecipe> stokedRecipeType,
            BlockPos pos,
            BlockState state
    ) {
        super(blockEntityType, pos, state);
        this.unstokedRecipeType = unstokedRecipeType;
        this.stokedRecipeType = stokedRecipeType;
    }

    @Override
    protected void loadAdditional(CompoundTag nbt, HolderLookup.Provider registryLookup) {
        super.loadAdditional(nbt, registryLookup);
        this.inventory.fromTag(nbt.getList("Inventory", Tag.TAG_COMPOUND), registryLookup);
        this.cookProgressTime = nbt.getInt("cookProgressTicks");
        this.isStoked = nbt.getBoolean("isStoked");
        this.slotsOccupied = nbt.getInt("slotsOccupied");
    }

    @Override
    protected void saveAdditional(CompoundTag nbt, HolderLookup.Provider registryLookup) {
        super.saveAdditional(nbt, registryLookup);
        nbt.put("Inventory", this.inventory.createTag(registryLookup));
        nbt.putInt("cookProgressTicks", this.cookProgressTime);
        nbt.putBoolean("isStoked", this.isStoked);
        nbt.putInt("slotsOccupied", this.slotsOccupied);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registryLookup) {
        CompoundTag nbtCompound = saveWithoutMetadata(registryLookup);
        nbtCompound.putInt("slotsOccupied", slotsOccupied);
        return nbtCompound;
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable(getBlockState().getBlock().getDescriptionId());
    }

    public static void tick(Level level, BlockPos pos, BlockState state, AbstractCookingPotBlockEntity blockEntity) {
        FireDataCluster fireDataCluster = FireDataCluster.fromWorld(level, pos);
        boolean isStoked = fireDataCluster.isStoked();
        if (isStoked != blockEntity.isStoked) {
            blockEntity.isStoked = isStoked;
            blockEntity.setChanged();
        }
        if (state.getValue(AbstractCookingPotBlock.TIP_DIRECTION) == Direction.UP) {
            blockEntity.cookItems(level, pos, fireDataCluster);
        }
        else {
            blockEntity.dumpItems(level, pos, state);
        }
    }

    protected void cookItems(Level level, BlockPos pos, FireDataCluster fireDataCluster) {
        if (!fireDataCluster.anyFirePresent()) {
            if (cookProgressTime != 0) {
                cookProgressTime = 0;
                setChanged();
            }
            return;
        }

        if (inventory.hasAnyMatching(itemStack -> itemStack.is(BwtItems.DUNG.get()))
                && inventory.hasAnyMatching(itemStack -> itemStack.getComponents().get(DataComponents.FOOD) != null)) {
            spoilFood();
        }

        if (fireDataCluster.getStokedFactor() > 0) {
            int stokedExplosivesCount = inventory.getItems().stream()
                    .filter(itemStack -> itemStack.is(BwtItemTags.STOKED_EXPLOSIVES))
                    .map(ItemStack::getCount)
                    .reduce(Integer::sum)
                    .orElse(0);
            if (stokedExplosivesCount > 0) {
                explode(level, pos, stokedExplosivesCount);
                return;
            }
        }

        RecipeManager recipeManager = level.getRecipeManager();
        CookingPotRecipeInput recipeInput = new CookingPotRecipeInput(inventory.getItems());

        if (fireDataCluster.isStoked()) {
            cookMatches(fireDataCluster, recipeManager.getRecipesFor(stokedRecipeType, recipeInput, level));
        }
        else {
            cookMatches(fireDataCluster, recipeManager.getRecipesFor(unstokedRecipeType, recipeInput, level));
        }
    }

    protected <R extends AbstractCookingPotRecipe> void cookMatches(FireDataCluster fireDataCluster, List<RecipeHolder<R>> matches) {
        if (matches.isEmpty()) {
            if (cookProgressTime != 0) {
                cookProgressTime = 0;
                setChanged();
            }
            return;
        }

        cookProgressTime = cookProgressTime + fireDataCluster.getDominantFireTypeFactor();
        if (cookProgressTime >= timeToCompleteCook) {
            cookProgressTime = 0;
            setChanged();
        }
        else {
            return;
        }

        // Cook the first recipe we can
        OrderedRecipeMatcher.getFirstRecipe(matches, inventory.getItems(), this::cookRecipe);
    }

    private void dumpItems(Level level, BlockPos pos, BlockState state) {
        Optional<ItemStack> firstItemToDump = inventory.getItems().stream()
                .filter(itemStack -> !itemStack.isEmpty())
                .findFirst();
        if (firstItemToDump.isEmpty()) {
            return;
        }

        ItemStack itemStack = firstItemToDump.get();

        if (itemStack.isEmpty()) {
            return;
        }

        Direction facing = state.getValue(AbstractCookingPotBlock.TIP_DIRECTION);
        BlockPosAndState dumpPosAndState = BlockPosAndState.of(level, pos.relative(facing));
        if (!dumpPosAndState.state().canBeReplaced() && !dumpPosAndState.state().getCollisionShape(level, dumpPosAndState.pos()).isEmpty()) {
            return;
        }
        ejectStack(level, itemStack, facing, dumpPosAndState);
    }

    private void ejectStack(Level level, ItemStack itemStack, Direction facing, BlockPosAndState dumpPosAndState) {
        int stackSizeToDump = Math.min(itemStack.getCount(), stackSizeToDrop);

        Vec3 entityPos = dumpPosAndState.pos().getCenter().subtract(0, 0.25f, 0);
        ItemEntity itemEntity = new ItemEntity(level, entityPos.x, entityPos.y, entityPos.z, itemStack.copyWithCount(stackSizeToDump));
        Vec3 itemVelocity = Vec3.atLowerCornerOf(facing.getNormal()).scale(0.1);
        itemEntity.setDeltaMovement(itemVelocity);
        itemEntity.setPickUpDelay(10);

        itemStack.shrink(stackSizeToDump);
        setChanged();
        level.addFreshEntity(itemEntity);
    }

    private static void explode(Level level, BlockPos pos, int stokedExplosivesCount) {
        level.destroyBlock(pos, true);
        float explosionStrength = Math.clamp(stokedExplosivesCount / 6.4f, 2f, 10f);
        level.explode(null, pos.getX(), pos.getY(), pos.getZ(), explosionStrength, true, Level.ExplosionInteraction.BLOCK);
    }

    @Override
    public int getContainerSize() {
        return inventory.getContainerSize();
    }

    @Override
    public boolean isEmpty() {
        return inventory.isEmpty();
    }

    @Override
    public ItemStack getItem(int slot) {
        return inventory.getItem(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        return inventory.removeItem(slot, amount);
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return inventory.removeItemNoUpdate(slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        inventory.setItem(slot, stack);
    }

    @Override
    public boolean stillValid(Player player) {
        return inventory.stillValid(player);
    }

    @Override
    public void clearContent() {
        inventory.clearContent();
    }

    public class Inventory extends SimpleContainer {
        public Inventory(int size) {
            super(size);
        }
        @Override
        public void setChanged() {
            AbstractCookingPotBlockEntity.this.setChanged();
        }
    }

    public boolean cookRecipe(AbstractCookingPotRecipe recipe) {
        // Work on a shadow copy so a failure partway through leaves the inventory untouched
        List<ItemStack> shadow = InventoryUtils.copyItems(inventory);
        List<ItemStack> remaindersAndResults = new ArrayList<>(recipe.getResults());
        // Spend ingredients
        for (IngredientWithCount ingredientWithCount : recipe.getIngredientsWithCount()) {
            int countToSpend = ingredientWithCount.count();
            if (InventoryUtils.countMatching(shadow, ingredientWithCount.ingredient()::test) < countToSpend) {
                return false;
            }
            int remaining = countToSpend;
            for (int slot = 0; slot < shadow.size() && remaining > 0; slot++) {
                ItemStack slotStack = shadow.get(slot);
                if (slotStack.isEmpty() || !ingredientWithCount.ingredient().test(slotStack)) {
                    continue;
                }
                int taken = Math.min(slotStack.getCount(), remaining);
                if (slotStack.getItem().hasCraftingRemainingItem()) {
                    Item remainder = slotStack.getItem().getCraftingRemainingItem();
                    if (remainder != null) {
                        remaindersAndResults.add(new ItemStack(remainder, taken));
                    }
                }
                slotStack.shrink(taken);
                if (slotStack.isEmpty()) {
                    shadow.set(slot, ItemStack.EMPTY);
                }
                remaining -= taken;
            }
        }
        // Add results
        for (ItemStack result : remaindersAndResults) {
            int inserted = InventoryUtils.insertStacking(shadow, result);
            if (inserted < result.getCount()) {
                return false;
            }
        }
        InventoryUtils.applyItems(shadow, inventory);
        return true;
    }

    public void spoilFood() {
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.isEmpty() || stack.getComponents().get(DataComponents.FOOD) == null) {
                continue;
            }
            inventory.setItem(slot, new ItemStack(BwtItems.FOUL_FOOD.get(), stack.getCount()));
        }
    }

    // Pick up items from above like a hopper
    public void onEntityCollided(Entity entity) {
        ItemStack itemStack;
        if (entity instanceof ItemEntity itemEntity && !(itemStack = itemEntity.getItem()).isEmpty()) {
            int count = itemStack.getCount();
            List<ItemStack> shadow = InventoryUtils.copyItems(inventory);
            int inserted = InventoryUtils.insertStacking(shadow, itemStack);
            if (inserted > 0) {
                InventoryUtils.applyItems(shadow, inventory);
                itemEntity.setItem(itemEntity.getItem().copyWithCount(count - inserted));
                this.inventory.setChanged();
            }
        }
    }

    // Update fill level texture
    @Override
    public void setChanged() {
        slotsOccupied = ((int) inventory.getItems().stream().filter(stack -> !stack.isEmpty()).count());
        if (level != null) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
        super.setChanged();
    }

    @Nullable
    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public boolean isStoked() {
        return isStoked;
    }
}
