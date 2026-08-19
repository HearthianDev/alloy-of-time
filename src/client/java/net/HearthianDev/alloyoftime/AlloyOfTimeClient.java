package net.HearthianDev.alloyoftime;

import net.HearthianDev.alloyoftime.records.PlayerInitPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;


public class AlloyOfTimeClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		// NOTE: PayloadTypeRegistry has 2 functions:
		//       - playS2C is for server -> client communication
		//       - playC2S is for client -> server communication

		PayloadTypeRegistry.clientboundPlay().register(PlayerInitPayload.TYPE, PlayerInitPayload.CODEC);

		ClientPlayNetworking.registerGlobalReceiver(PlayerInitPayload.TYPE, (payload, context) ->
			context.client().execute(() -> {
				Player player = context.client().player;

				assert player != null;
				player.sendSystemMessage(Component.literal("[DEBUG] metal " + payload.initPlayer()));
				player.sendSystemMessage(Component.literal("[DEBUG] awakening " + payload.hasAwaken()));
			})
		);
	}
}