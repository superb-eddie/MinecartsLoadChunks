package net.devdude.minecarts_load_chunks.mixin;

import net.devdude.minecarts_load_chunks.MinecartsLoadChunks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.VehicleEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractMinecartEntity.class)
public abstract class AbstractMinecartEntityMixin extends VehicleEntity {

    @Unique
    private long chunkTicketExpiryTicks = 0;

    public AbstractMinecartEntityMixin(EntityType<?> entityType, World world) {
        super(entityType, world);
    }

    @Unique
    private static long addMinecartTicket(ServerWorld world, ChunkPos chunkPos) {
        world.getChunkManager().addTicket(MinecartsLoadChunks.MINECART_TICKET_TYPE, chunkPos, 2);
        return MinecartsLoadChunks.MINECART_TICKET_TYPE.expiryTicks();
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void updateTicket(CallbackInfo ci) {
        World world = this.getEntityWorld();

        if (world.isClient()) {
            return;
        }

        if (chunkTicketExpiryTicks > 0) {
            chunkTicketExpiryTicks -= 1;
        }

        // A minimum velocity so triggering chunk loading behavior has to be somewhat intentional
        if (chunkTicketExpiryTicks <= 0L && getVelocity().length() > 0.1) {
            chunkTicketExpiryTicks = addMinecartTicket((ServerWorld) world, this.getChunkPos());
        }
    }
}
