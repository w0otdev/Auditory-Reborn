package dev.syfe.auditory.mixin.items;

import dev.syfe.auditory.sound.ItemSoundAccess;
import dev.syfe.auditory.sound.SoundCacheManager;
import dev.syfe.auditory.sound.SwingSoundProfile;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

// Weapon Swinging Sounds

@Mixin(LivingEntity.class)
public abstract class WeaponSwingMixin extends Entity {

    @Shadow public abstract ItemStack getItemInHand(InteractionHand interactionHand);

    public WeaponSwingMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(
        at = @At(value = "NEW",
            target = "(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;)Lnet/minecraft/network/protocol/game/ClientboundSwingAnimationPacket;"),
        method = "swing(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;Z)Z"
    )
    private void auditory_swingSounds(InteractionHand interactionHand, SwingAnimation swingAnimation, boolean sendToSelf, CallbackInfoReturnable<Boolean> cir) {
        ItemStack itemStack = this.getItemInHand(interactionHand);
        SwingSoundProfile profile = itemStack.isEmpty()
            ? SoundCacheManager.getFistSwingProfile()
            : ((ItemSoundAccess) itemStack.getItem()).auditory$getSwingSound();
        if (profile != null) {
            Level level = this.level();
            level.playSound(null, this.getX(), this.getY(), this.getZ(), profile.sound(), SoundSource.PLAYERS,
                profile.volume(), profile.pitchBase() + level.getRandom().nextFloat() * profile.pitchRange());
        }
    }
}
