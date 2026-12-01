package dev.syfe.auditory.mixin.items;

import dev.syfe.auditory.sound.ItemSoundAccess;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Consumable.class)
public class FoodEatingSoundsMixin {

    @ModifyVariable(
        method = "emitParticlesAndSounds",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;playSound(Lnet/minecraft/sounds/SoundEvent;FF)V"
        )
    )
    private SoundEvent auditory_changeItemEatingSound(SoundEvent original, RandomSource random, LivingEntity entity, ItemStack stack, int count) {
        SoundEvent override = ((ItemSoundAccess) stack.getItem()).auditory$getEatingSound();
        return override != null ? override : original;
    }
}
