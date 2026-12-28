package com.daruks.allowmultimovepackets

import com.daruks.allowmultimovepackets.registry.ModDataComponents
import com.daruks.allowmultimovepackets.registry.ModItems
import net.fabricmc.api.ModInitializer
import net.minecraft.resources.Identifier

object AllowMultiMovePacketsMod : ModInitializer {
    const val MOD_ID: String = "allowmultimovepackets"

    fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)

    override fun onInitialize() {
        ModDataComponents.register()
        ModItems.register()
    }
}
