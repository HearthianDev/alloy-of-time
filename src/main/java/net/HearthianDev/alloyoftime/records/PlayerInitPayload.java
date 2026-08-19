package net.HearthianDev.alloyoftime.records;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;

public record PlayerInitPayload(Integer initPlayer, Boolean hasAwaken) implements CustomPacketPayload {
    public static final Identifier PAYLOAD_ID =  Identifier.fromNamespaceAndPath(MODID, "initial_sync");

    public static final CustomPacketPayload.Type<PlayerInitPayload> TYPE = new CustomPacketPayload.Type<>(PAYLOAD_ID);

    public static final StreamCodec<RegistryFriendlyByteBuf, PlayerInitPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.INT,
            PlayerInitPayload::initPlayer,
            ByteBufCodecs.BOOL,
            PlayerInitPayload::hasAwaken,
            PlayerInitPayload::new
    );

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}