package dev.tonimatas.packetfixer.mixins;

import dev.tonimatas.packetfixer.util.Config;
import net.minecraft.network.FriendlyByteBuf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(FriendlyByteBuf.class)
public abstract class FriendlyByteBufMixin {
    @ModifyVariable(method = "readUtf(I)Ljava/lang/String;", at = @At("HEAD"), argsOnly = true)
    private int packetfixer$readUtf$newSize(int maxLength) {
        return maxLength == FriendlyByteBuf.MAX_STRING_LENGTH ? Config.getStringSize() : maxLength;
    }

    @ModifyVariable(method = "writeUtf(Ljava/lang/String;I)Lnet/minecraft/network/FriendlyByteBuf;", at = @At("HEAD"), argsOnly = true)
    private int packetfixer$writeUtf$newSize(int maxLength) {
        return maxLength == FriendlyByteBuf.MAX_STRING_LENGTH ? Config.getStringSize() : maxLength;
    }
}
