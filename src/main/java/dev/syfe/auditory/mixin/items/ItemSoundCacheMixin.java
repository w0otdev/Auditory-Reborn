package dev.syfe.auditory.mixin.items;

import dev.syfe.auditory.sound.ItemSoundAccess;
import dev.syfe.auditory.sound.SwingSoundProfile;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Item.class)
public abstract class ItemSoundCacheMixin implements ItemSoundAccess {

    @Unique
    private volatile SoundEvent auditory$eatingSound;

    @Unique
    private volatile SwingSoundProfile auditory$swingSound;

    @Override
    public SoundEvent auditory$getEatingSound() {
        return this.auditory$eatingSound;
    }

    @Override
    public void auditory$setEatingSound(SoundEvent sound) {
        this.auditory$eatingSound = sound;
    }

    @Override
    public SwingSoundProfile auditory$getSwingSound() {
        return this.auditory$swingSound;
    }

    @Override
    public void auditory$setSwingSound(SwingSoundProfile profile) {
        this.auditory$swingSound = profile;
    }
}
