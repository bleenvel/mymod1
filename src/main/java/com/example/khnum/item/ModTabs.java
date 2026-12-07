package com.example.khnum.item;

import com.example.khnum.KhnumMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KhnumMod.MODID);

    public static final RegistryObject<CreativeModeTab> KHNUM_TAB = TABS.register("khnum_tab",
        () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.STAND_ARROW.get()))
            .title(Component.translatable("itemGroup.khnum"))
            .displayItems((params, output) -> output.accept(ModItems.STAND_ARROW.get()))
            .build());
}