package net.HearthianDev.alloyoftime;

import net.HearthianDev.alloyoftime.records.PlayerInitPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;


public class AlloyOfTimeClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		// NOTE: PayloadTypeRegistry has 2 functions:
		//       - playS2C is for server -> client communication
		//       - playC2S is for client -> server communication

		PayloadTypeRegistry.playS2C().register(PlayerInitPayload.ID, PlayerInitPayload.CODEC);

		ClientPlayNetworking.registerGlobalReceiver(PlayerInitPayload.ID, (payload, context) -> context.client().execute(() -> {
			ClientPlayerEntity player = context.client().player;

			assert player != null;
			player.sendMessage(Text.literal("[DEBUG] metal " + payload.initPlayer()));
			player.sendMessage(Text.literal("[DEBUG] awakening " + payload.hasAwaken()));
		}));
	}
}