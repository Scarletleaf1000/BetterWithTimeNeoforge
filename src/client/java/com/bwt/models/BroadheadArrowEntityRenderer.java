package com.bwt.models;

import com.bwt.BetterWithTime;
import com.bwt.entities.BroadheadArrowEntity;
import com.bwt.utils.Id;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

@OnlyIn(Dist.CLIENT)
public class BroadheadArrowEntityRenderer extends ArrowRenderer<BroadheadArrowEntity> {
    public static final ResourceLocation TEXTURE = Id.of("textures/entity/broadhead_arrows.png");

    public BroadheadArrowEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public @NotNull ResourceLocation getTextureLocation(BroadheadArrowEntity arrowEntity) {
        return TEXTURE;
    }
}