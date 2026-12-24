package net.pcal.fwportals.client.mixins;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.Minecraft;
import net.pcal.fwportals.client.ClientService;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {

    @Redirect(
            method = "renderLevel",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/renderer/state/level/PlayerRenderState;portalEffectIntensity:F"
            )
    )
    private float fwportals$suppressBlockedPortalEffectInRender(PlayerRenderState renderState) {
        LocalPlayer player = Minecraft.getInstance().player;
        return ClientService.getInstance().shouldSuppressPortalEffect(player) ? 0.0F : renderState.portalEffectIntensity;
    }
}
