package com.daruks.allowmultimovepackets.mixin;

import com.daruks.allowmultimovepackets.item.XpTomeItem;
import com.daruks.allowmultimovepackets.registry.ModItems;
import com.mojang.serialization.DataResult;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.component.BundleContents;
import org.apache.commons.lang3.math.Fraction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BundleContents.class)
public abstract class BundleContentsMixin {
    @Inject(method = "getWeight", at = @At("HEAD"), cancellable = true)
    private static void allowXpTomeOneSixtyFourthWeight(
        ItemInstance item,
        CallbackInfoReturnable<DataResult<Fraction>> cir
    ) {
        if (item.is(ModItems.XP_TOME)) {
            cir.setReturnValue(XpTomeItem.BUNDLE_WEIGHT);
        }
    }
}
