package com.bwt.recipes;

import com.bwt.utils.Id;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public record BlockIngredient(Optional<TagKey<Block>> optionalBlockTagKey, Optional<Block> optionalBlock) implements ICustomIngredient {

    public static BlockIngredient fromBlock(Block block) {
        return new BlockIngredient(Optional.empty(), Optional.of(block));
    }

    public static BlockIngredient fromTag(TagKey<Block> tagKey) {
        return new BlockIngredient(Optional.of(tagKey), Optional.empty());
    }

    @Override
    public boolean test(ItemStack stack) {
        if (stack.getItem() instanceof BlockItem blockItem) {
            return test(blockItem.getBlock());
        }
        return false;
    }

    @Override
    public Stream<ItemStack> getItems() {
        return getMatchingBlocks().stream().map(Block::asItem).map(Item::getDefaultInstance);
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    public IngredientType<?> getType() {
        return BwtRecipes.BLOCK_INGREDIENT.get();
    }

    public List<ItemStack> getMatchingStacks() {
        return getItems().toList();
    }

    public boolean test(Block block) {
        return optionalBlockTagKey.filter(blockTagKey -> block.defaultBlockState().is(blockTagKey)).isPresent()
                || optionalBlock.filter(block::equals).isPresent();
    }

    public List<Block> getMatchingBlocks() {
        return Stream.concat(
                this.optionalBlockTagKey
                        .map(BuiltInRegistries.BLOCK::getTagOrEmpty)
                        .map(blocks -> StreamSupport.stream(blocks.spliterator(), false))
                        .orElse(Stream.of())
                        .map(Holder::value),
                this.optionalBlock.stream()
        ).toList();
    }


    public static class Serializer {
        public static final MapCodec<BlockIngredient> CODEC = createCodec();
        public static final StreamCodec<RegistryFriendlyByteBuf, BlockIngredient> PACKET_CODEC = StreamCodec.of(
                Serializer::write, Serializer::read
        );

        public static MapCodec<BlockIngredient> createCodec() {
            return RecordCodecBuilder.mapCodec(instance ->
                    instance.group(
                            TagKey.hashedCodec(Registries.BLOCK).optionalFieldOf("blockTag").forGetter(blockIngredient -> blockIngredient.optionalBlockTagKey),
                            BuiltInRegistries.BLOCK.byNameCodec().optionalFieldOf("block").forGetter(blockIngredient -> blockIngredient.optionalBlock)
                    ).apply(instance, BlockIngredient::new)
            );
        }


        public static BlockIngredient read(RegistryFriendlyByteBuf buf) {
            ResourceLocation blockTagKeyId = buf.readResourceLocation();
            Optional<TagKey<Block>> blockTagKey = blockTagKeyId.getNamespace().isBlank() ? Optional.empty() : Optional.of(TagKey.create(Registries.BLOCK, blockTagKeyId));
            ResourceLocation blockId = buf.readResourceLocation();
            Block block = BuiltInRegistries.BLOCK.get(blockId);
            return new BlockIngredient(blockTagKey, block.equals(Blocks.AIR) ? Optional.empty() : Optional.of(block));
        }

        public static void write(RegistryFriendlyByteBuf buf, BlockIngredient ingredient) {
            buf.writeResourceLocation(ingredient.optionalBlockTagKey.map(TagKey::location).orElse(Id.of("", "")));
            buf.writeResourceLocation(ingredient.optionalBlock.map(BuiltInRegistries.BLOCK::getKey).orElse(Id.of("", "")));
        }
    }
}
