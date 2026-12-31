package com.bwt.recipes;


import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;

import java.util.Arrays;
import java.util.stream.Stream;

public record IngredientWithCount(Ingredient ingredient, int count) implements ICustomIngredient {
    public static final Serializer SERIALIZER = new Serializer();
    public static final IngredientWithCount EMPTY = new IngredientWithCount(Ingredient.EMPTY, 0);

    public static IngredientWithCount fromStack(ItemStack stack) {
        return new IngredientWithCount(Ingredient.of(stack), stack.getCount());
    }

    public static IngredientWithCount fromTag(TagKey<Item> itemTag, int count) {
        return new IngredientWithCount(Ingredient.of(itemTag), count);
    }

    public static IngredientWithCount fromTag(TagKey<Item> itemTag) {
        return new IngredientWithCount(Ingredient.of(itemTag), 1);
    }

    @Override
    public boolean test(ItemStack itemStack) {
        return ingredient.test(itemStack) && itemStack.getCount() >= count;
    }

    @Override
    public Stream<ItemStack> getItems() {
        return Arrays.stream(ingredient.getItems())
              .map(stack -> stack.copyWithCount(count))
              .filter(ingredient);
    }

    @Override
    public boolean isSimple() {
        return false;
    }

    @Override
    public IngredientType<?> getType() {
        return BwtRecipes.INGREDIENT_WITH_COUNT.get();
    }

    public static class Serializer {
        public static final MapCodec<IngredientWithCount> ALLOW_EMPTY_CODEC = createCodec(Ingredient.CODEC);
        public static final MapCodec<IngredientWithCount> DISALLOW_EMPTY_CODEC = createCodec(Ingredient.CODEC_NONEMPTY);
        public static final StreamCodec<RegistryFriendlyByteBuf, IngredientWithCount> PACKET_CODEC = StreamCodec.of(
              Serializer::write, Serializer::read
        );

        public static MapCodec<IngredientWithCount> createCodec(Codec<Ingredient> ingredientCodec) {
            return RecordCodecBuilder.mapCodec(instance ->
                  instance.group(
                        ingredientCodec.fieldOf("ingredient").forGetter(IngredientWithCount::ingredient),
                        Codec.INT.optionalFieldOf("count", 1).forGetter(IngredientWithCount::count)
                  ).apply(instance, IngredientWithCount::new)
            );
        }

        public static IngredientWithCount read(RegistryFriendlyByteBuf buf) {
            Ingredient base = Ingredient.CONTENTS_STREAM_CODEC.decode(buf);
            int count = buf.readInt();
            return new IngredientWithCount(base, count);
        }

        public static void write(RegistryFriendlyByteBuf buf, IngredientWithCount ingredient) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buf, ingredient.ingredient);
            buf.writeInt(ingredient.count);
        }
    }
}
