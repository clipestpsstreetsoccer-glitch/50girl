package com.venice.girls.registry;

import com.venice.girls.GirlsMod;
import com.venice.girls.data.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.*;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, GirlsMod.MODID);

    static {
        for (GirlProfile p : GirlRegistry.ALL) {
            ITEMS.register(p.key() + "_spawn_egg", () ->
                new ForgeSpawnEggItem(() -> ModEntities.ALL.get(p).get(), p.eggColor1(), p.eggColor2(),
                    new Item.Properties()));
        }
    }
}
