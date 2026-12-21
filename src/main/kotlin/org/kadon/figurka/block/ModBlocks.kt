package org.kadon.figurka.block

import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.neoforged.neoforge.registries.DeferredRegister
import org.kadon.figurka.Figurka
import org.kadon.figurka.ModItems
import thedarkcolour.kotlinforforge.neoforge.forge.getValue

object ModBlocks {
    val REGISTRY = DeferredRegister.createBlocks(Figurka.ID)

    val LOGO_ENERGY_DRINK_BLOCK: Block by REGISTRY.register("logo_energy_drink_block") { ->
        FacingBlock(
            BlockBehaviour.Properties.of()
                .strength(0.5f)
                .sound(SoundType.NETHERITE_BLOCK)
        )
    }

    val LOGO_WHITE_ENERGY_DRINK_BLOCK: Block by REGISTRY.register("logo_white_energy_drink_block") { ->
        FacingBlock(
            BlockBehaviour.Properties.of()
                .strength(0.5f)
                .sound(SoundType.NETHERITE_BLOCK)
        )
    }

    val UGOL_BLOCK: Block by REGISTRY.register("ugol_block") { ->
        FacingBlock(
            BlockBehaviour.Properties.of()
                .strength(0.5f)
                .sound(SoundType.NETHERITE_BLOCK)
        )
    }

    val UGOL_BLOCK_ITEM = ModItems.ITEMS.registerSimpleBlockItem("ugol_block") { ->
        UGOL_BLOCK
    }

    val LOGO_ENERGY_DRINK_BLOCK_ITEM = ModItems.ITEMS.registerSimpleBlockItem("logo_energy_drink_block") {
        LOGO_ENERGY_DRINK_BLOCK
    }

    val LOGO_WHITE_ENERGY_DRINK_BLOCK_ITEM = ModItems.ITEMS.registerSimpleBlockItem("logo_white_energy_drink_block") {
        LOGO_WHITE_ENERGY_DRINK_BLOCK
    }
}
