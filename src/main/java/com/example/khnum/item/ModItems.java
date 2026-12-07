package com.example.khnum.item;

import com.example.khnum.KhnumMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, KhnumMod.MODID);

    public static final RegistryObject<Item> STAND_ARROW = ITEMS.register("stand_arrow",
        () -> new StandArrowItem(new Item.Properties().stacksTo(1)));
}