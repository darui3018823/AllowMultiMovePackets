package com.daruks.allowmultimovepackets.mixin

import com.daruks.allowmultimovepackets.item.XpTomeItem
import com.daruks.allowmultimovepackets.registry.ModItems
import com.daruks.allowmultimovepackets.xp.XpMath
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.Identifier
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.Shadow
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(CreativeModeTab::class)
abstract class CreativeModeTabMixin {
    @Shadow
    private lateinit var displayItems: MutableCollection<ItemStack>

    @Shadow
    private lateinit var displayItemsSearchTab: MutableSet<ItemStack>

    @Inject(method = ["buildContents"], at = [At("TAIL")])
    private fun appendXpTomeToToolsTab(
        parameters: CreativeModeTab.ItemDisplayParameters,
        ci: CallbackInfo,
    ) {
        val self = this as Any as CreativeModeTab
        val key = BuiltInRegistries.CREATIVE_MODE_TAB.getResourceKey(self).orElse(null) ?: return
        if (key.identifier() != Identifier.withDefaultNamespace("tools_and_utilities")) return

        val emptyTome = ItemStack(ModItems.XP_TOME)
        val fullTome = XpTomeItem.createWithXp(XpMath.MAX_XP)

        displayItems.add(emptyTome)
        displayItems.add(fullTome)
        displayItemsSearchTab.add(emptyTome)
        displayItemsSearchTab.add(fullTome)
    }
}
