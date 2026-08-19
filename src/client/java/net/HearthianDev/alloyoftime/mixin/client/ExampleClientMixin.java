package net.HearthianDev.alloyoftime.mixin.client;

import com.mojang.authlib.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.net.Proxy;

@Mixin(MinecraftClient.class)
public class ExampleClientMixin {
	@Inject(at = @At("HEAD"), method = "unauthenticated")
	private static void unauthenticatedMixin(Proxy proxy, CallbackInfoReturnable<MinecraftClient> cir) {
		// This code is injected into the start of MinecraftClient.run()V
	}
}