package net.devdude.minecarts_load_chunks;

import net.fabricmc.api.ModInitializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.world.ChunkTicketType;

public class MinecartsLoadChunks implements ModInitializer {
    public final static ChunkTicketType MINECART_TICKET_TYPE = Registry.register(
            Registries.TICKET_TYPE,
            "minecart",
            new ChunkTicketType(
                    40L,
                    ChunkTicketType.SERIALIZE |
                            ChunkTicketType.FOR_LOADING |
                            ChunkTicketType.FOR_SIMULATION));

    @Override
    public void onInitialize() {
    }
}
