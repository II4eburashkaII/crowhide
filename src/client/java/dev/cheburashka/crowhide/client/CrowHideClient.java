package dev.cheburashka.crowhide.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.cheburashka.crowhide.CrowHide;
import dev.cheburashka.crowhide.client.model.CrowModel;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.PolarBearRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.PacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

import static dev.cheburashka.crowhide.CrowHide.LOGGER;
import static org.apache.commons.lang3.RandomUtils.nextDouble;

public class CrowHideClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(CrowHide.id("general"));

    private KeyMapping ACTIVATE_KEY = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.crowhide.trigger",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_V,
                    this.CATEGORY
            ));

    private static int animationTickNeed = 80;

    private enum AnimationState {IDLE, DISAPPEARING};
    private static AnimationState animationState = AnimationState.IDLE;

    private SimpleParticleType activateParticle = ParticleTypes.SMOKE;

    private Double randomDouble = 0.8;

    private static int ticksRemaining = 0;

    @Override
    public void onInitializeClient() {
        LOGGER.info("CrowHide client initialized!");

        CrowModel crowModel = new CrowModel(CrowModel.createBodyLayer().bakeRoot());

        EntityRenderState entityRenderState = new EntityRenderState();

        Identifier texture = CrowHide.id("textures/entity/crow.png");

        LevelRenderEvents.COLLECT_SUBMITS.register(context -> {
            Player player = Minecraft.getInstance().player;
            if (player == null) {return;}

            SubmitNodeCollector collector = context.submitNodeCollector();

            PoseStack poseStack = context.poseStack();
            poseStack.pushPose();

            var cameraPos = context.levelState().cameraRenderState.pos;

            poseStack.translate(player.getX() + 1 - cameraPos.x, player.getY() + 1.5 - cameraPos.y, player.getZ() - cameraPos.z);
            poseStack.scale(1.0F, -1.0F, -1.0F);

            entityRenderState.ageInTicks = context.levelState().gameTime % 12 + context.levelState().cameraRenderState.cameraEntityPartialTicks;

            collector.submitModel(crowModel, entityRenderState, poseStack, texture, 0xF000F0, OverlayTexture.NO_OVERLAY, 0);

            poseStack.popPose();
        });

        LOGGER.info("CrowHide model created!");
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) {
                animationState = AnimationState.IDLE;
                ticksRemaining = 0;
                return;
            }

            while (this.ACTIVATE_KEY.consumeClick()) {

                if (animationState == AnimationState.IDLE) {
                    client.player.sendSystemMessage(Component.literal("Key pressed | You are spawning crows!"));
                    animationState = AnimationState.DISAPPEARING;
                    ticksRemaining = animationTickNeed;

                    CreateParticle(activateParticle, client, randomDouble);

                }
            }
            if (animationState == AnimationState.DISAPPEARING) {
                ticksRemaining -= 1;

                //if (client.player.Avatar)

                if (ticksRemaining == 0) {
                    client.player.sendSystemMessage(Component.literal("Key pressed | You are visible now!"));
                    animationState = AnimationState.IDLE;
                }

                if (ticksRemaining % 4 == 0){
                    CreateParticle(activateParticle, client, randomDouble);
                }
            }
        });
    }

    private void CreateParticle(SimpleParticleType particleType, Minecraft client_, Double pardon){
        Double randomX = (nextDouble() * pardon) - (pardon * 0.5);
        Double randomZ = (nextDouble() * pardon) - (pardon * 0.5);
        client_.level.addParticle(particleType, client_.player.getX() + randomX, client_.player.getY(), client_.player.getZ() + randomZ, 0, 0.1, 0);
    }

    public static boolean shouldHideLegs(){
        return animationState == AnimationState.DISAPPEARING && ticksRemaining <= animationTickNeed - 10;
    }
    public static boolean shouldHideUpperBody(){
        return animationState == AnimationState.DISAPPEARING && ticksRemaining <= animationTickNeed - 20;
    }
    public static boolean shouldHideHead(){
        return animationState == AnimationState.DISAPPEARING && ticksRemaining <= animationTickNeed - 30;
    }
    public boolean isEffectActive(){
        return animationState == AnimationState.DISAPPEARING;
    }

}