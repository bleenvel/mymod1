package com.example.khnum;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "khnum")
public class KhnumServerEvents {

    @SubscribeEvent
    public static void onAggro(LivingChangeTargetEvent event) {
        if (event.getEntity() instanceof Mob && event.getNewTarget() instanceof Player player) {
            if (player.getPersistentData().contains("khnum_disguise")) {
                event.setCanceled(true);
            }
        }
    }
}