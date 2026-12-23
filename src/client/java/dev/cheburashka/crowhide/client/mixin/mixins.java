package dev.cheburashka.crowhide.client.mixin;

import dev.cheburashka.crowhide.client.CrowHideClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;


@Mixin(AvatarRenderer.class)
public class mixins {
    @Inject(at = @At("RETURN"), method = "extractRenderState")
    private void init(Avatar entity, AvatarRenderState state, float partialTicks, CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if (player == null || state.id != player.getId() || state.isSpectator) {
            return;
        }
        if (CrowHideClient.shouldHideHead()){
            state.isInvisible = true;
            state.isInvisibleToPlayer = true;
        }
    }
}