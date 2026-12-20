package org.kadon.figurka

import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.neoforged.neoforge.items.ItemHandlerHelper.giveItemToPlayer

class UseItemPKM(properties: Properties) : Item(properties) {

    override fun use(level: Level, player: Player, usedHand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(usedHand)


        if (!level.isClientSide) {
            giveItemToPlayer(player, ItemStack(ModItems.UGOL.get(), 8))
            giveItemToPlayer(player, ItemStack(ModItems.COFEIN_CHECER.get(), 1))
            stack.shrink(1)
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
    }

}