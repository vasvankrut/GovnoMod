package org.kadon.figurka

import net.minecraft.sounds.SoundEvent
import net.minecraft.sounds.SoundEvents
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.UseAnim
import net.minecraft.world.level.Level

class EnergyDrinkItem(properties: Properties) : Item(properties) {

    companion object {
        const val NBT_DRINK_COUNT = "figurka_energy_count"
        const val NBT_DRINK_COUNT_P = "figurka_energy_count_p"
    }

    override fun getUseAnimation(stack: ItemStack): UseAnim = UseAnim.DRINK

    override fun getDrinkingSound(): SoundEvent = SoundEvents.GENERIC_DRINK

    override fun getEatingSound(): SoundEvent = SoundEvents.GENERIC_DRINK

    override fun finishUsingItem(stack: ItemStack, level: Level, entity: LivingEntity): ItemStack {
        val isWhite = stack.`is`(ModItems.WHITE_ENERGY_DRINK)
        val isMonstor = stack.`is`(ModItems.ENERGY_DRINK)
        val result = super.finishUsingItem(stack, level, entity)

        if (!level.isClientSide && entity is Player) {
            val data = entity.persistentData

            val currentCount = data.getInt(NBT_DRINK_COUNT)
            val figurka_energy_count_p = data.getInt(NBT_DRINK_COUNT_P)

            val newCount = if (figurka_energy_count_p <= 1) {
                currentCount + 1
            } else {
                currentCount
            }

            data.putInt(NBT_DRINK_COUNT, newCount)

            if (newCount > 25) {
                entity.removeEffect(MobEffects.MOVEMENT_SPEED)
                entity.removeEffect(MobEffects.DIG_SPEED)
                entity.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 1))
                entity.addEffect(MobEffectInstance(MobEffects.CONFUSION, 1200, 1))
                entity.addEffect(MobEffectInstance(MobEffects.WITHER, 2400, 1))
                entity.addEffect(MobEffectInstance(MobEffects.POISON, 1200, 1))
                entity.addEffect(MobEffectInstance(MobEffects.HUNGER, 6000, 1))
            } else if (newCount > 15) {
                entity.removeEffect(MobEffects.MOVEMENT_SPEED)
                entity.removeEffect(MobEffects.DIG_SPEED)
                entity.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 1))
                entity.addEffect(MobEffectInstance(MobEffects.CONFUSION, 1200, 1))
                entity.addEffect(MobEffectInstance(MobEffects.POISON, 1200, 0))
                entity.addEffect(MobEffectInstance(MobEffects.HUNGER, 6000, 0))
            } else if (newCount > 10) {
                entity.removeEffect(MobEffects.MOVEMENT_SPEED)
                entity.removeEffect(MobEffects.DIG_SPEED)
                entity.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 1))
                entity.addEffect(MobEffectInstance(MobEffects.CONFUSION, 1200, 1))
                entity.addEffect(MobEffectInstance(MobEffects.HUNGER, 6000, 0))
            } else if (newCount > 5) {
                entity.removeEffect(MobEffects.MOVEMENT_SPEED)
                entity.removeEffect(MobEffects.DIG_SPEED)
                entity.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 600, 1))
                entity.addEffect(MobEffectInstance(MobEffects.CONFUSION, 1200, 0))
            } else {
                if (isWhite) {
                    entity.addEffect(MobEffectInstance(MobEffects.DIG_SPEED, 900, 0))
                } else if (isMonstor) {
                    entity.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1200, 0))
                }
            }
        }

        return result
    }
}
