package dev.cheburashka.crowhide.client.mixin;

import dev.cheburashka.crowhide.CrowHide;
import dev.cheburashka.crowhide.client.CrowHideClient;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class muteSoundsMixin {
    @Inject(at = @At("HEAD"), method = "walkingStepSound", cancellable = true)
    private void init(final BlockPos onPos, final BlockState onState, CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if ((Object) this == player) {
            if (CrowHideClient.shouldHideHead()) {
                ci.cancel();
            }
        }

    }
}
