package com.bwt.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Map;

public class TrackedDataHandlers {
    public static final DeferredRegister<EntityDataSerializer<?>> ENTITY_DATA_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.ENTITY_DATA_SERIALIZERS, Id.MOD_ID);

    public static final DeferredHolder<EntityDataSerializer<?>, EntityDataSerializer<Map<Vec3i, BlockState>>> BLOCK_STATE_MAP =
            ENTITY_DATA_SERIALIZERS.register("block_state_map", () -> EntityDataSerializer.forValueType(new StreamCodec<RegistryFriendlyByteBuf, Map<Vec3i, BlockState>>() {
               @Override
               public Map<Vec3i, BlockState> decode(RegistryFriendlyByteBuf buf) {
                  return buf.readMap(RegistryFriendlyByteBuf::readBlockPos, innerBuf -> Block.BLOCK_STATE_REGISTRY.byId(innerBuf.readInt()));
               }

               @Override
               public void encode(RegistryFriendlyByteBuf buf, Map<Vec3i, BlockState> map) {
                  buf.writeMap(map, (innerBuf, key) -> innerBuf.writeBlockPos(new BlockPos(key)), (innerBuf, value) -> innerBuf.writeInt(Block.BLOCK_STATE_REGISTRY.getId(value)));
               }
            }));
   public static final DeferredHolder<EntityDataSerializer<?>, EntityDataSerializer<Map<Vec3i, CompoundTag>>> BLOCK_ENTITY_MAP =
         ENTITY_DATA_SERIALIZERS.register("block_entity_map", () -> EntityDataSerializer.forValueType(new StreamCodec<RegistryFriendlyByteBuf, Map<Vec3i, CompoundTag>>() {
            @Override
            public Map<Vec3i, CompoundTag> decode(RegistryFriendlyByteBuf buf) {
               return buf.readMap(
                     b -> b.readBlockPos(),
                     b -> b.readNbt()
               );
            }

            @Override
            public void encode(RegistryFriendlyByteBuf buf, Map<Vec3i, CompoundTag> map) {
               buf.writeMap(map, (innerBuf, key) -> innerBuf.writeBlockPos(new BlockPos(key)), RegistryFriendlyByteBuf::writeNbt);
            }
         }));
}
