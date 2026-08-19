package net.HearthianDev.alloyoftime.mixin;

import com.mojang.authlib.GameProfile;
import net.HearthianDev.alloyoftime.Interfaces.AotPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.Random;

@Mixin(ServerPlayer.class)
public class ServerPlayerEntityMixin extends Player implements AotPlayer {
	@Unique
	private Integer metal;
	@Unique
	private Boolean awaken = false;

	@Unique
	Random random = new Random();

	public ServerPlayerEntityMixin(Level level, GameProfile profile) {
		super(level, profile);
	}

	@Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
	private void writeCustomDataToNbtMixin(ValueOutput output, CallbackInfo ci) {
		if (aot_getMetal().isPresent()) {
			output.putInt("aot_metal", this.metal);
		}
		output.putBoolean("aot_awaken", this.awaken);
	}
//	@Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
//	private void writeCustomDataToNbtMixin(NbtCompound tag, CallbackInfo ci) {
//		NbtCompound metalTag = new NbtCompound();
//		if (aot_getMetal().isPresent()) {
//			metalTag.putInt("metal", this.metal);
//		}
//		metalTag.putBoolean("awaken", this.awaken);
//
//		tag.put("alloyoftime", metalTag);
//
//	}

	@Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
	private void readCustomDataFromNbtMixin(ValueInput input, CallbackInfo ci) {
		this.metal = input.getInt("aot_metal").isPresent() ? input.getInt("aot_metal").get() : null;
		this.awaken = input.getBooleanOr("aot_awaken", false);
	}
//	@Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
//	private void readCustomDataFromNbtMixin(NbtCompound tag, CallbackInfo ci) {
//		NbtCompound metalTag = tag.getCompound("alloyoftime");
//		this.metal = metalTag.contains("metal") ? metalTag.getInt("metal") : null;
//		this.awaken = metalTag.contains("awaken") && metalTag.getBoolean("awaken");
//	}

	@Unique
	private Optional<Integer> aot_getMetal() {
		return Optional.ofNullable(this.metal);
	}

	@Override
	public Integer aot_initPlayer() {
		if (this.metal == null) {
			this.metal = random.nextInt(3);
			this.awaken = false;
		}

		return this.metal;
	}

	@Override
	public Boolean aot_hasAwaken() {
		return this.awaken;
	}

	@Override
	public void aot_awaken() {
		this.awaken = true;
	}

	@Shadow
	public @org.jspecify.annotations.Nullable GameType gameMode() {
		return null;
	}
}