package dev.syfe.auditory.mixin.items;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import dev.syfe.auditory.Auditory;
import dev.syfe.auditory.sound.ModSoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Plays an egg cracking sound when a spawn egg is used

@Mixin(EntityType.class)
public class SpawnEggUseSoundMixin {

    @Inject(at = @At("RETURN"), method = "spawn(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/EntitySpawnReason;ZZ)Lnet/minecraft/world/entity/Entity;")
    private void auditory_spawnEggSound(ServerLevel serverLevel, ItemStack itemStack, LivingEntity owner, BlockPos blockPos, EntitySpawnReason spawnReason, boolean bl, boolean bl2, CallbackInfoReturnable<Entity> cir) {
        if (itemStack != null && Auditory.getConfig().item_sounds.spawn_egg_sounds && itemStack.getItem() instanceof SpawnEggItem) {
            serverLevel.playSound(null, blockPos.getX(), blockPos.getY(), blockPos.getZ(), ModSoundEvents.ITEM_SPAWN_EGG_USE_HOLDER, SoundSource.NEUTRAL, 1.0F, 1.0F);
        }
    }
}
