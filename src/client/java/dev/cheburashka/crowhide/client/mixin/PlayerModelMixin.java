package dev.cheburashka.crowhide.client.mixin;

import dev.cheburashka.crowhide.client.CrowHideClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerModel.class)
public class PlayerModelMixin {
    @Unique
    private boolean crowhide$headNeedsRestore;

    @Unique
    private boolean crowhide$previousHeadVisibility;

    @Inject(
            method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V",
            at = @At("HEAD")
    )
    private void crowhide$restoreHead(AvatarRenderState state, CallbackInfo ci) {
        if (crowhide$headNeedsRestore) {
            PlayerModel model = (PlayerModel) (Object) this;
            model.head.visible = crowhide$previousHeadVisibility;
            crowhide$headNeedsRestore = false;
        }
    }

    @Inject(
            method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V",
            at = @At("RETURN")
    )
    private void crowhide$applyVisibility(AvatarRenderState state, CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if (player == null || state.id != player.getId() || state.isSpectator) {
            return;
        }

        PlayerModel model = (PlayerModel) (Object) this;

        if (CrowHideClient.shouldHideLegs()) {
            model.leftLeg.visible = false;
            model.rightLeg.visible = false;
        }

        if (CrowHideClient.shouldHideUpperBody()) {
            model.leftArm.visible = false;
            model.rightArm.visible = false;
            model.body.visible = false;
        }

        if (CrowHideClient.shouldHideHead()) {
            crowhide$previousHeadVisibility = model.head.visible;
            crowhide$headNeedsRestore = true;
            model.head.visible = false;
        }
    }
}