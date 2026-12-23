package com.venice.girls;

import com.venice.girls.entity.CompanionEntity;
import com.venice.girls.registry.ModEntities;
import com.venice.girls.registry.ModItems;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GirlsMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonEvents {

    @SubscribeEvent
    public static void attributes(EntityAttributeCreationEvent e) {
        ModEntities.ALL.values().forEach(ro ->
            e.put(ro.get(), CompanionEntity.createAttributes().build()));
    }

    @SubscribeEvent
    public static void spawnPlacements(SpawnPlacementRegisterEvent e) {
        ModEntities.ALL.values().forEach(ro ->
            e.register(ro.get(), SpawnPlacements.Type.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                CompanionEntity::checkGirlSpawnRules,
                SpawnPlacementRegisterEvent.Operation.REPLACE));
    }

    @SubscribeEvent
    public static void creativeTabs(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            ModItems.ITEMS.getEntries().forEach(ro -> e.accept(ro.get()));
        }
    }
}