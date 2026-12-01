package dev.syfe.auditory.mixin.blocks;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.syfe.auditory.sound.BlockSoundAccess;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

// Any blocks in the respective tags will use the respective sound group.

@Mixin(BlockBehaviour.class)
abstract class BlockSoundsMixin implements BlockSoundAccess {

    @Unique
    private volatile SoundType auditory$overrideSoundType;

    @Unique
    private volatile boolean auditory$suppressFallSound;

    @Override
    public SoundType auditory$getOverrideSoundType() {
        return this.auditory$overrideSoundType;
    }

    @Override
    public void auditory$setOverrideSoundType(SoundType soundType) {
        this.auditory$overrideSoundType = soundType;
    }

    @Override
    public boolean auditory$isSuppressFallSound() {
        return this.auditory$suppressFallSound;
    }

    @Override
    public void auditory$setSuppressFallSound(boolean suppress) {
        this.auditory$suppressFallSound = suppress;
    }

    @ModifyReturnValue(method = "getSoundType", at = @At("RETURN"))
    private SoundType auditory_alterSoundType(SoundType original) {
        SoundType override = this.auditory$overrideSoundType;
        return override != null ? override : original;
    }
}