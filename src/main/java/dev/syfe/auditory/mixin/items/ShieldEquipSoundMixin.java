package dev.syfe.auditory.mixin.items;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.equipment.Equippable;
import dev.syfe.auditory.sound.ModSoundEvents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class ShieldEquipSoundMixin {

    // Shields now have a unique equipping sound

    @Inject(method = "getEquipSound", at = @At("HEAD"), cancellable = true)
    private void auditory_shieldEquipSound(EquipmentSlot slot, ItemStack itemStack, Equippable equippable, CallbackInfoReturnable<Holder<SoundEvent>> cir) {
        if (itemStack.getItem() instanceof ShieldItem) {
            cir.setReturnValue(Holder.direct(ModSoundEvents.ITEM_SHIELD_EQUIP));
        }
    }
}
