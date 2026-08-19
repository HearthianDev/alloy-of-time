package net.HearthianDev.alloyoftime.records;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

import static net.HearthianDev.alloyoftime.AlloyOfTime.MODID;

public record PlayerInitPayload(Integer initPlayer, Boolean hasAwaken) implements CustomPayload {
    public static final Identifier PAYLOAD_ID =  Identifier.of(MODID, "initial_sync");

    public static final CustomPayload.Id<PlayerInitPayload> ID = new CustomPayload.Id<>(PAYLOAD_ID);

    public static final PacketCodec<RegistryByteBuf, PlayerInitPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER,
            PlayerInitPayload::initPlayer,
            PacketCodecs.BOOL,
            PlayerInitPayload::hasAwaken,
            PlayerInitPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}