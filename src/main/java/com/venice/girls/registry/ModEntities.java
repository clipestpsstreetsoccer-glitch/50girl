package com.venice.girls.registry;

import com.venice.girls.GirlsMod;
import com.venice.girls.data.*;
import com.venice.girls.entity.CompanionEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.*;
import net.minecraftforge.registries.*;
import java.util.*;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GirlsMod.MODID);
    public static final Map<GirlProfile, RegistryObject<EntityType<CompanionEntity>>> ALL = new LinkedHashMap<>();
    private static Map<EntityType<?>, GirlProfile> reverse;

    static {
        for (GirlProfile p : GirlRegistry.ALL) {
            MobCategory cat = (p.rule() == SpawnRule.NIGHT || p.rule() == SpawnRule.CAVE)
                ? MobCategory.MONSTER : MobCategory.CREATURE;
            RegistryObject<EntityType<CompanionEntity>> ro = ENTITIES.register(p.key(), () ->
                EntityType.Builder.<CompanionEntity>of((t, l) -> new CompanionEntity(t, l, p), cat)
                    .sized(0.7f, 1.85f).clientTrackingRange(10)
                    .build(new ResourceLocation(GirlsMod.MODID, p.key()).toString()));
            ALL.put(p, ro);
        }
    }

    public static GirlProfile profileOf(EntityType<?> type) {
        if (reverse == null) {
            reverse = new HashMap<>();
            ALL.forEach((p, ro) -> { if (ro.isPresent()) reverse.put(ro.get(), p); });
        }
        return reverse.get(type);
    }
}
