package dev.syfe.auditory.mixin.items;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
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

@Mixin(LivingEntity.class)
public abstract class ShieldEquipSoundMixin {

    // Shields now have a unique equipping sound

    @ModifyReturnValue(method = "getEquipSound", at = @At("RETURN"))
    private Holder<SoundEvent> auditory_shieldEquipSound(Holder<SoundEvent> original, EquipmentSlot slot, ItemStack itemStack, Equippable equippable) {
        return itemStack.getItem() instanceof ShieldItem ? ModSoundEvents.ITEM_SHIELD_EQUIP_HOLDER : original;
    }
}
