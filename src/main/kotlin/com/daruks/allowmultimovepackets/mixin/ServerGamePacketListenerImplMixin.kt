package com.daruks.allowmultimovepackets.mixin

import net.minecraft.server.network.ServerGamePacketListenerImpl
import org.objectweb.asm.Opcodes
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Redirect

@Mixin(ServerGamePacketListenerImpl::class)
abstract class ServerGamePacketListenerImplMixin {
    @Redirect(
        method = ["handleMovePlayer"],
        at = [
            At(
                value = "FIELD",
                target = "Lnet/minecraft/server/network/ServerGamePacketListenerImpl;receivedPositionThisTick:Z",
                opcode = Opcodes.GETFIELD,
            ),
        ],
    )
    private fun allowMultiplePositionPacketsPerTick(instance: ServerGamePacketListenerImpl): Boolean = false
}
