package org.kadon.figurka

import net.minecraft.world.item.Item
import net.neoforged.neoforge.registries.DeferredRegister

object ModItems {
    val ITEMS: DeferredRegister.Items = DeferredRegister.createItems(Figurka.ID)
    val ENERGY_DRINK = ITEMS.registerSimpleItem("energy_drink", Item.Properties())
    val EMPTY_ENERGY_DRINK = ITEMS.registerSimpleItem("empty_energy_drink", Item.Properties())
    val LOGO_ENERGY_DRINK = ITEMS.registerSimpleItem("logo_energy_drink", Item.Properties())
    val WHITE_ENERGY_DRINK = ITEMS.registerSimpleItem("white_energy_drink", Item.Properties())
    val LOGO_WHITE_ENERGY_DRINK = ITEMS.registerSimpleItem("logo_white_energy_drink", Item.Properties())
}
