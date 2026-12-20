package org.kadon.figurka

import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.world.item.CreativeModeTab
import net.neoforged.neoforge.registries.DeferredRegister
import org.kadon.figurka.block.ModBlocks
import thedarkcolour.kotlinforforge.neoforge.forge.getValue

object ModCreativeTabs {
    val CREATIVE_MODE_TABS: DeferredRegister<CreativeModeTab> =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Figurka.ID)

    val FIGURKA_TAB: CreativeModeTab by CREATIVE_MODE_TABS.register("figurka_tab") { -> //энергосы
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.${Figurka.ID}.figurka_tab"))
            .icon { ModItems.ENERGY_DRINK.toStack() }
            .displayItems { _, output ->
                output.accept(ModItems.EMPTY_ENERGY_DRINK)
                output.accept(ModItems.ENERGY_DRINK)
                output.accept(ModItems.WHITE_ENERGY_DRINK)
//                output.accept(ModItems.LOGO_ENERGY_DRINK)
//                output.accept(ModItems.LOGO_WHITE_ENERGY_DRINK)
//                output.accept(ModBlocks.LOGO_ENERGY_DRINK_BLOCK_ITEM)
//                output.accept(ModBlocks.LOGO_WHITE_ENERGY_DRINK_BLOCK_ITEM)
            }
            .build()
    }
    val FIGURKA_TAB_2: CreativeModeTab by CREATIVE_MODE_TABS.register("figurka_tab_2") { -> //ингридиенты
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.${Figurka.ID}.figurka_tab_2"))
            .icon { ModItems.LOGO_ENERGY_DRINK.toStack() }
            .displayItems { _, output ->
                output.accept(ModItems.LOGO_ENERGY_DRINK)
                output.accept(ModItems.LOGO_WHITE_ENERGY_DRINK)
                output.accept(ModItems.KARTON)
//                output.accept(ModBlocks.LOGO_ENERGY_DRINK_BLOCK_ITEM)
//                output.accept(ModBlocks.LOGO_WHITE_ENERGY_DRINK_BLOCK_ITEM)
            }
            .build()
    }
    val FIGURKA_TAB_3: CreativeModeTab by CREATIVE_MODE_TABS.register("figurka_tab_3") { ->//предметы
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.${Figurka.ID}.figurka_tab_3"))
            .icon { ModItems.COFEIN_CHECER.toStack() }
            .displayItems { _, output ->
                output.accept(ModItems.COFEIN_CHECER)
                output.accept(ModItems.APTECHKA)
                output.accept(ModItems.UGOL)
                output.accept(ModItems.SHIPUCHKA)
                output.accept(ModItems.ADRENALIN)
            }
            .build()
    }
    val FIGURKA_TAB_4: CreativeModeTab by CREATIVE_MODE_TABS.register("figurka_tab_4") { -> //блоки
        CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.${Figurka.ID}.figurka_tab_4"))
            .icon { ModBlocks.LOGO_ENERGY_DRINK_BLOCK_ITEM.toStack() }
            .displayItems { _, output ->
                output.accept(ModBlocks.LOGO_ENERGY_DRINK_BLOCK_ITEM)
                output.accept(ModBlocks.LOGO_WHITE_ENERGY_DRINK_BLOCK_ITEM)
                output.accept(ModBlocks.UGOL_BLOCK_ITEM)
            }
            .build()
    }
}
