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

class  AntiCoffeineItem(properties: Properties) : Item(properties) {
    companion object {
        const val NBT_DRINK_COUNT_P = "figurka_energy_count_p"
    }


    override fun getUseAnimation(stack: ItemStack): UseAnim = UseAnim.EAT

    override fun getDrinkingSound(): SoundEvent = SoundEvents.GENERIC_EAT

    override fun getEatingSound(): SoundEvent = SoundEvents.GENERIC_EAT

    override fun finishUsingItem(stack: ItemStack, level: Level, entity: LivingEntity): ItemStack {
        val result = super.finishUsingItem(stack, level, entity)

        if (!level.isClientSide && entity is Player) {
            val data = entity.persistentData

            val currentCount = data.getInt(EnergyDrinkItem.NBT_DRINK_COUNT)

            val newCount = (currentCount - 3).coerceAtLeast(0)

            entity.addEffect(MobEffectInstance(MobEffects.CONFUSION, 200, 0))
            entity.addEffect(MobEffectInstance(MobEffects.HUNGER, 300, 1))
            entity.addEffect(MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 150, 0))

            data.putInt(EnergyDrinkItem.NBT_DRINK_COUNT, newCount)
        }
        return result

    }
}