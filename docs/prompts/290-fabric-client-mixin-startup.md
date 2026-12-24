# Pass 290: Fix Fabric Client Startup on Minecraft 26.3

Status: Partially completed
Date: 2026-12-23

## Prompt

'just run-fabric' fails to start minecraft with an error.  please run this yourself and confirm that you've fixed the error.  Description: Initializing game

java.lang.RuntimeException: Mixin transformation of net.minecraft.client.renderer.GameRenderer failed

Caused by: org.spongepowered.asm.mixin.injection.throwables.InjectionError: Critical injection failure: Redirector fwportals$suppressBlockedPortalEffectInTick(Lnet/minecraft/client/player/LocalPlayer;)F in fwportals.client.mixins.json:GameRendererMixin from mod fwportals failed injection check, (0/1) succeeded. Scanned 0 target(s). No refMap loaded.

Minecraft Version: 26.3

## Outcome

- Removed the stale tick redirect and updated render suppression to read the Minecraft 26.3 `PlayerRenderState.portalEffectIntensity` field.
- `./gradlew clean build --console=plain` passed, including existing tests.
- `just run-fabric` passed mixin transformation and initialized the mod's client service, then SDL failed because this environment has no display device. Full window startup remains unverified here.
