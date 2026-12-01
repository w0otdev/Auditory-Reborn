package dev.syfe.auditory.mixin.entities;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import dev.syfe.auditory.Auditory;
import dev.syfe.auditory.sound.ModSoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Plays a plopping sound when the player drops an item

@Mixin(ServerPlayer.class)
public abstract class ItemDropSoundMixin extends Player {

    protected ItemDropSoundMixin(Level level, com.mojang.authlib.GameProfile gameProfile) {
        super(level, gameProfile);
    }

    // TAIL injects before the last return
    @Inject(method = "drop(Lnet/minecraft/world/item/ItemStack;ZLnet/minecraft/util/Prediction;)Lnet/minecraft/world/entity/item/ItemEntity;", at = @At("TAIL"))
    private void auditory_itemDropSound(ItemStack itemStack, boolean bl, Prediction prediction, CallbackInfoReturnable<ItemEntity> cir) {
        if (cir.getReturnValue() != null && !this.isDeadOrDying() && !this.isRemoved() && Auditory.getConfig().misc_sounds.item_drop_sounds) {
            this.level().playSound(null, this.getX(), this.getY(), this.getZ(), ModSoundEvents.ENTITY_PLAYER_DROP_ITEM, SoundSource.PLAYERS, 0.4F, 1.0F + this.level().getRandom().nextFloat() * 0.4F);
        }
    }
}
