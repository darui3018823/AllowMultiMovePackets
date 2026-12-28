package com.daruks.allowmultimovepackets.registry

import com.daruks.allowmultimovepackets.AllowMultiMovePacketsMod
import com.daruks.allowmultimovepackets.item.XpTomeItem
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.Rarity

object ModItems {
    private val XP_TOME_KEY: ResourceKey<Item> = ResourceKey.create(
        Registries.ITEM,
        AllowMultiMovePacketsMod.id("xp_tome"),
    )

    @JvmField
    val XP_TOME: XpTomeItem = Registry.register(
        BuiltInRegistries.ITEM,
        XP_TOME_KEY,
        XpTomeItem(
            Item.Properties()
                .setId(XP_TOME_KEY)
                .stacksTo(1)
                .rarity(Rarity.UNCOMMON)
                .component(ModDataComponents.STORED_XP, 0),
        ),
    )

    fun register() {
        // Trigger object initialization during ModInitializer.onInitialize().
    }
}
