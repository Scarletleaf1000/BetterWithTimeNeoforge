package com.bwt.entities;

import com.bwt.utils.Id;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BwtEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, Id.MOD_ID);

    // The canvas entity intentionally uses the vanilla namespace, matching the original
    // registration which used a bare "canvas" path.
    private static final DeferredRegister<EntityType<?>> MC_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, "minecraft");

    public static final DeferredHolder<EntityType<?>, EntityType<WindmillEntity>> WINDMILL = ENTITY_TYPES.register(
            "windmill",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<WindmillEntity>) WindmillEntity::new,
                    MobCategory.MISC
            ).clientTrackingRange(10).build("windmill")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<WaterWheelEntity>> WATER_WHEEL = ENTITY_TYPES.register(
            "water_wheel",
            () -> EntityType.Builder.of(
                (EntityType.EntityFactory<WaterWheelEntity>) WaterWheelEntity::new,
                MobCategory.MISC
            ).clientTrackingRange(10).build("water_wheel")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<MovingRopeEntity>> MOVING_ROPE = ENTITY_TYPES.register(
            "moving_rope",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<MovingRopeEntity>) MovingRopeEntity::new,
                    MobCategory.MISC
            )
            .sized(0.98f, 0.98f)
            .build("moving_rope")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<BroadheadArrowEntity>> BROADHEAD_ARROW = ENTITY_TYPES.register(
            "broadhead_arrow",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<BroadheadArrowEntity>) BroadheadArrowEntity::new,
                    MobCategory.MISC
            )
            .sized(0.5f, 0.5f)
            .clientTrackingRange(4)
            .updateInterval(20)
            .build("broadhead_arrow")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<RottedArrowEntity>> ROTTED_ARROW = ENTITY_TYPES.register(
            "rotted_arrow",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<RottedArrowEntity>) RottedArrowEntity::new,
                    MobCategory.MISC
            )
            .sized(0.5f, 0.5f)
            .clientTrackingRange(4)
            .updateInterval(20)
            .build("rotted_arrow")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<DynamiteEntity>> DYNAMITE = ENTITY_TYPES.register(
            "dynamite",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<DynamiteEntity>) DynamiteEntity::new,
                    MobCategory.MISC
            )
            .sized(0.25f, 0.40f)
            .clientTrackingRange(4)
            .updateInterval(20)
            .build("dynamite")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<MiningChargeEntity>> MINING_CHARGE = ENTITY_TYPES.register(
            "mining_charge",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<MiningChargeEntity>) MiningChargeEntity::new,
                    MobCategory.MISC
            )
            .fireImmune()
            .sized(0.98f, 0.98f)
            .clientTrackingRange(10)
            .updateInterval(10)
            .build("mining_charge")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<SoulUrnProjectileEntity>> SOUL_URN_PROJECTILE = ENTITY_TYPES.register(
            "soul_urn",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<SoulUrnProjectileEntity>) SoulUrnProjectileEntity::new,
                    MobCategory.MISC
            )
            .sized(0.25f, 0.40f)
            .clientTrackingRange(6)
            .updateInterval(20)
            .build("soul_urn")
    );
    public static final DeferredHolder<EntityType<?>, EntityType<CanvasEntity>> CANVAS = MC_ENTITY_TYPES.register(
            "canvas",
            () -> EntityType.Builder.of(
                    (EntityType.EntityFactory<CanvasEntity>) CanvasEntity::new,
                    MobCategory.MISC
            )
            .sized(0.5F, 0.5F)
            .clientTrackingRange(10)
            .updateInterval(Integer.MAX_VALUE)
            .build("canvas")
    );

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
        MC_ENTITY_TYPES.register(modEventBus);
    }
}
