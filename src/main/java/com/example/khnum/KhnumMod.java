package com.example.khnum;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod("khnum")
public class KhnumMod {
    public static final String MODID = "khnum";

    public KhnumMod(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        com.example.khnum.item.ModItems.ITEMS.register(bus);
        com.example.khnum.item.ModTabs.TABS.register(bus);
        NetworkHandler.init(); // <-- Важно
    }
}