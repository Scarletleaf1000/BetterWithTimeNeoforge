package com.bwt.models;

import com.bwt.entities.RottedArrowEntity;
import com.bwt.utils.Id;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class RottedArrowEntityRenderer extends ArrowRenderer<RottedArrowEntity> {
    public static final ResourceLocation TEXTURE = Id.of("textures/entity/rotted_arrows.png");

    public RottedArrowEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(RottedArrowEntity arrowEntity) {
        return TEXTURE;
    }
}