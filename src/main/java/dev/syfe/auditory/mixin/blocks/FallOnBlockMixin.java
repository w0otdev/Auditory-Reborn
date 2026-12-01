package dev.syfe.auditory.mixin.blocks;

import dev.syfe.auditory.Auditory;
import dev.syfe.auditory.sound.BlockSoundAccess;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Block.class)
public abstract class FallOnBlockMixin {

    // Plays block stepping sound when entities fall onto any block while not crouching

    @Inject(method = "fallOn", at = @At("RETURN"))
    private void auditory_fallSound(Level level, BlockState blockState, BlockPos blockPos, Entity entity, double fallDistance, CallbackInfo ci) {
        if (level.isClientSide() || !Auditory.getConfig().block_sounds.falling_in_place_sound) {
            return;
        }
        if (entity instanceof LivingEntity && !entity.isCrouching() && !blockState.isAir()
            && !((BlockSoundAccess) (Object) this).auditory$isSuppressFallSound() && !((Object) this instanceof LiquidBlock)) {
            SoundType soundType = blockState.getSoundType();
            level.playSound(null, blockPos, soundType.getStepSound(), SoundSource.BLOCKS, soundType.getVolume() * 0.15F, soundType.getPitch());
        }
    }
}
