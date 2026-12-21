package org.kadon.figurka

import net.minecraft.network.chat.Component
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.effect.MobEffects




class CaffeineCheckerItem(properties: Properties) : Item(properties) {

    override fun use(level: Level, player: Player, usedHand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(usedHand)


        if (!level.isClientSide) {
            val caffeineLevel = player.persistentData.getInt(EnergyDrinkItem.NBT_DRINK_COUNT)
            player.addEffect(MobEffectInstance(MobEffects.WITHER, 26, 1))
            player.sendSystemMessage(Component.literal("Уровень кофеина: $caffeineLevel. Опасное значение: 5"))
        }

        player.cooldowns.addCooldown(this, 10)

        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
    }
}
