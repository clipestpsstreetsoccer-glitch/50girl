package com.venice.girls.client;

import com.venice.girls.entity.CompanionEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CompanionModel extends GeoModel<CompanionEntity> {
    @Override
    public ResourceLocation getModelResource(CompanionEntity g) {
        return new ResourceLocation("girls", g.profile().geo());
    }
    @Override
    public ResourceLocation getTextureResource(CompanionEntity g) {
        return new ResourceLocation("girls", g.profile().texture(g.expression()));
    }
    @Override
    public ResourceLocation getAnimationResource(CompanionEntity g) {
        return new ResourceLocation("girls", "animations/girl.animation.json");
    }
}
