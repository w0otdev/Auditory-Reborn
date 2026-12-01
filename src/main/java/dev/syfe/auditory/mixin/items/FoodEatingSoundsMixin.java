package dev.syfe.auditory.mixin.items;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import dev.syfe.auditory.misc.AuditoryTags;
import dev.syfe.auditory.sound.ModSoundEvents;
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
        if (stack.is(AuditoryTags.DRIED_KELP_SOUNDS)) {
            return ModSoundEvents.DRIED_KELP_EAT;
        }
        else if (stack.is(AuditoryTags.SOFT_FRUIT_SOUNDS)) {
            return ModSoundEvents.SOFT_FRUIT_EAT;
        }
        else if (stack.is(AuditoryTags.CRUNCHY_FRUIT_SOUNDS)) {
            return ModSoundEvents.CRUNCHY_FRUIT_EAT;
        }
        else if (stack.is(AuditoryTags.STEW_SOUNDS)) {
            return ModSoundEvents.STEW_EAT;
        }
        else if (stack.is(AuditoryTags.VEGETABLE_SOUNDS)) {
            return ModSoundEvents.VEGETABLE_EAT;
        }
        return original;
    }
}
