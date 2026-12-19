package org.kadon.figurka

import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item
import net.neoforged.neoforge.registries.DeferredRegister
import org.kadon.figurka.EnergyDrinkItem

object ModItems {
    val ITEMS: DeferredRegister.Items = DeferredRegister.createItems(Figurka.ID)
    val EMPTY_ENERGY_DRINK = ITEMS.registerSimpleItem("empty_energy_drink", Item.Properties())
    val LOGO_ENERGY_DRINK = ITEMS.registerSimpleItem("logo_energy_drink", Item.Properties())
    val LOGO_WHITE_ENERGY_DRINK = ITEMS.registerSimpleItem("logo_white_energy_drink", Item.Properties())

    private val MONSTOR_DRINK: FoodProperties by lazy {
        FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.2f)
            .alwaysEdible()
            .usingConvertsTo(EMPTY_ENERGY_DRINK)
            .build()
    }

    private val WHITE_MONSTOR_DRINK: FoodProperties by lazy {
        FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.2f)
            .alwaysEdible()
            .usingConvertsTo(EMPTY_ENERGY_DRINK)
            .build()
    }


    val ENERGY_DRINK = ITEMS.registerItem("energy_drink") { props ->
        EnergyDrinkItem(props.stacksTo(64).food(MONSTOR_DRINK))
    }

    val WHITE_ENERGY_DRINK = ITEMS.registerItem("white_energy_drink") { props ->
        EnergyDrinkItem(props.stacksTo(64).food(WHITE_MONSTOR_DRINK))
    }

    val COFEIN_CHECER = ITEMS.registerItem("coffein_checer") { props ->
        CaffeineCheckerItem(props.stacksTo(1))
    }

    private val EAT_UGOL: FoodProperties by lazy {
        FoodProperties.Builder()
            .nutrition(0)
            .saturationModifier(0f)
            .alwaysEdible()
            .build()
    }

    val UGOL = ITEMS.registerItem("ugol") { props ->
        AntiCoffeineItem(props.stacksTo(16).food(EAT_UGOL))
    }
    val APTECHKA = ITEMS.registerItem("aptechka") { props ->
        AptechkaItems(props.stacksTo(1))
    }

    private val EAT_SHIPUCHKA: FoodProperties by lazy {
        FoodProperties.Builder()
            .nutrition(0)
            .saturationModifier(0f)
            .alwaysEdible()
            .build()
    }

    private val EAT_ADRENALIN: FoodProperties by lazy {
        FoodProperties.Builder()
            .nutrition(0)
            .saturationModifier(0f)
            .alwaysEdible()
            .build()
    }

    val SHIPUCHKA = ITEMS.registerItem("shipuchka") { props ->
        AntiCoffeineItem(props.stacksTo(16).food(EAT_SHIPUCHKA))
    }

    val ADRENALIN = ITEMS.registerItem("adrenalin") { props ->
        AntiCoffeineItem(props.stacksTo(16).food(EAT_ADRENALIN))
    }
}