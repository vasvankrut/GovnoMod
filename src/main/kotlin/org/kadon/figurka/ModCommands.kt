package org.kadon.figurka

import com.mojang.brigadier.CommandDispatcher
import com.mojang.brigadier.arguments.IntegerArgumentType
import net.minecraft.commands.CommandSourceStack
import net.minecraft.commands.Commands
import net.minecraft.commands.arguments.EntityArgument
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerPlayer

object ModCommands {

    fun register(dispatcher: CommandDispatcher<CommandSourceStack>) {
        dispatcher.register(
            Commands.literal("caffeine")
                // Требуем права оператора (уровень 2 — как у /gamemode или /give)
                .requires { source -> source.hasPermission(2) }
                .then(
                    Commands.literal("set")
                        // Вариант 1: /caffeine set <игрок> <значение>
                        .then(
                            Commands.argument("target", EntityArgument.player())
                                .then(
                                    Commands.argument("amount", IntegerArgumentType.integer(0))
                                        .executes { context ->
                                            val target = EntityArgument.getPlayer(context, "target")
                                            val amount = IntegerArgumentType.getInteger(context, "amount")
                                            setCaffeine(context.source, target, amount)
                                        }
                                )
                        )
                        // Вариант 2: /caffeine set <значение> (для самого себя)
                        .then(
                            Commands.argument("amount", IntegerArgumentType.integer(0))
                                .executes { context ->
                                    val player = context.source.playerOrException
                                    val amount = IntegerArgumentType.getInteger(context, "amount")
                                    setCaffeine(context.source, player, amount)
                                }
                        )
                )
        )
    }

    private fun setCaffeine(source: CommandSourceStack, target: ServerPlayer, amount: Int): Int {
        target.persistentData.putInt(EnergyDrinkItem.NBT_DRINK_COUNT, amount)

        source.sendSuccess(
            { Component.literal("Уровень кофеина для ${target.name.string} установлен на $amount") },
            true
        )
        return 1
    }
}
