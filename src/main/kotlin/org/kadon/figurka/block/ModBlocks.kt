package org.kadon.figurka.block

import org.kadon.figurka.Figurka
import org.kadon.figurka.ModItems
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.neoforged.neoforge.registries.DeferredRegister

import thedarkcolour.kotlinforforge.neoforge.forge.getValue

object ModBlocks {
    val REGISTRY = DeferredRegister.createBlocks(Figurka.ID)

    val TEST_BLOCK: Block by REGISTRY.register("logo_energy_drink_block") { ->
        FacingBlock(
            BlockBehaviour.Properties.of()
                .strength(2.0f)
                .sound(SoundType.NETHERITE_BLOCK)
        )
    }

    val TEST_BLOCK_ITEM = ModItems.ITEMS.registerSimpleBlockItem("logo_energy_drink_block") { TEST_BLOCK }
}
