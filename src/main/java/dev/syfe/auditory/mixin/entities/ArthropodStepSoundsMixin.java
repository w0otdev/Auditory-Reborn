package dev.syfe.auditory.mixin.entities;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Endermite;
import net.minecraft.world.entity.monster.Silverfish;
import dev.syfe.auditory.Auditory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Allows for Endermites & Silverfish to play their stepping sound

@Mixin({Endermite.class, Silverfish.class})
public class ArthropodStepSoundsMixin {

    @ModifyReturnValue(method = "getMovementEmission", at = @At("RETURN"))
    private Entity.MovementEmission auditory_enableStepSounds(Entity.MovementEmission original) {
        return Auditory.getConfig().misc_sounds.silverfish_step_sounds ? Entity.MovementEmission.ALL : original;
    }
}
