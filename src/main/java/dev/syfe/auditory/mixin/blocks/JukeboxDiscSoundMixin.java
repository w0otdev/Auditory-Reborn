package dev.syfe.auditory.mixin.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import dev.syfe.auditory.Auditory;
import dev.syfe.auditory.sound.ModSoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Plays a sound when a disc is inserted or ejected from a jukebox

@Mixin(JukeboxBlockEntity.class)
public abstract class JukeboxDiscSoundMixin extends BlockEntity {

    public JukeboxDiscSoundMixin(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
    }

    @Inject(method = "setTheItem",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/entity/JukeboxBlockEntity;notifyItemChangedInJukebox(Z)V",
                    shift = At.Shift.AFTER
            )
    )
    private void auditory_ejectDiscSound(ItemStack itemStack, CallbackInfo ci) {
        if (this.level != null && !this.level.isClientSide() && itemStack.isEmpty() && Auditory.getConfig().block_sounds.jukebox_sounds) {
            BlockPos pos = this.getBlockPos();
            this.level.playSound(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, ModSoundEvents.BLOCK_JUKEBOX_EJECT_HOLDER, SoundSource.BLOCKS, 1.0F, 0.8f + this.level.getRandom().nextFloat() * 0.4F);
        }
    }

    @Inject(method = "setTheItem", at = @At("HEAD"))
    private void auditory_insertDiscSound(ItemStack itemStack, CallbackInfo ci) {
        if (this.level != null && !this.level.isClientSide() && !itemStack.isEmpty()
            && Auditory.getConfig().block_sounds.jukebox_sounds && itemStack.has(DataComponents.JUKEBOX_PLAYABLE)) {
            BlockPos pos = this.getBlockPos();
            this.level.playSound(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, ModSoundEvents.BLOCK_JUKEBOX_USE_HOLDER, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
    }
}
