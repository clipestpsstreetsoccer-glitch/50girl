package com.venice.girls.registry;

import com.venice.girls.GirlsMod;
import com.venice.girls.data.*;
import com.venice.girls.entity.CompanionEntity;
import net.minecraft.world.entity.*;
import net.minecraftforge.registries.*;
import java.util.*;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GirlsMod.MODID);
    public static final Map<GirlProfile, RegistryObject<EntityType<CompanionEntity>>> ALL = new LinkedHashMap<>();

    static {
        for (GirlProfile p : GirlRegistry.ALL) {
            RegistryObject<EntityType<CompanionEntity>> ro = ENTITIES.register(p.key(), () ->
                EntityType.Builder.of((t, l) -> new CompanionEntity(t, l, p), MobCategory.CREATURE)
                    .sized(0.7f, 1.85f).clientTrackingRange(10).build(p.key()));
            ALL.put(p, ro);
        }
    }
}
