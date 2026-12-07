package com.example.khnum.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class StandArrowItem extends Item {
    public StandArrowItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            // Проверяем, есть ли уже стенд
            if (!player.getPersistentData().getBoolean("khnum_awakened")) {
                player.getPersistentData().putBoolean("khnum_awakened", true);
                player.displayClientMessage(Component.literal("§eВы пробудили стенд: Khnum!"), false);
                player.getItemInHand(hand).shrink(1); // Стрела исчезает после использования
            } else {
                player.displayClientMessage(Component.literal("§cУ вас уже есть стенд!"), true);
            }
        }
        return InteractionResultHolder.success(player.getItemInHand(hand));
    }
}