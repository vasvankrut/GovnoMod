package org.kadon.figurka

import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.event.RegisterCommandsEvent
import net.neoforged.neoforge.event.tick.PlayerTickEvent

object ModEvents {

    private const val DECAY_INTERVAL_TICKS = 6000

    @SubscribeEvent
    fun onRegisterCommands(event: RegisterCommandsEvent) {
        ModCommands.register(event.dispatcher)
    }

    @SubscribeEvent
    fun onPlayerTick(event: PlayerTickEvent.Post) {
        val player = event.entity
        if (player.level().isClientSide) return

        if (player.tickCount % DECAY_INTERVAL_TICKS == 0) {
            val data = player.persistentData
            val count = data.getInt(EnergyDrinkItem.NBT_DRINK_COUNT)
            if (count > 0) {
                data.putInt(EnergyDrinkItem.NBT_DRINK_COUNT, count - 1)
            }
        }
    }
}
