package dev.syfe.auditory.mixin.items;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.level.Level;
import dev.syfe.auditory.Auditory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Lead Attaching Sounds

@Mixin(Leashable.class)
public interface LeadAttachSoundMixin {

    @Inject(method = "setLeashedTo(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/entity/Entity;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerChunkCache;sendToTrackingPlayers(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/network/protocol/Packet;)V"))
    private static <E extends Entity & Leashable> void auditory_leashSound(E entity, Entity entity2, boolean bl, CallbackInfo ci) {
        if (Auditory.getConfig().item_sounds.lead_sounds) {
            Level level = entity.level();
            level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.LEAD_TIED, SoundSource.NEUTRAL, 0.5F, 0.8f + level.getRandom().nextFloat() * 0.4F);
        }
    }

    @Inject(method = "tickLeash(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Leashable;dropLeash()V", shift = Shift.AFTER))
    private static <E extends Entity & Leashable> void auditory_unleashSound(ServerLevel serverLevel, E entity, CallbackInfo ci) {
        if (Auditory.getConfig().item_sounds.lead_sounds) {
            serverLevel.playSound(null, entity.getX(), entity.getY(), entity.getZ(), SoundEvents.LEAD_UNTIED, SoundSource.NEUTRAL, 0.5F, 0.8f + serverLevel.getRandom().nextFloat() * 0.4F);
        }
    }
}
