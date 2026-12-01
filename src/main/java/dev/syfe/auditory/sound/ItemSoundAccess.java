package dev.syfe.auditory.sound;

import net.minecraft.sounds.SoundEvent;

public interface ItemSoundAccess {
    SoundEvent auditory$getEatingSound();
    void auditory$setEatingSound(SoundEvent sound);
    SwingSoundProfile auditory$getSwingSound();
    void auditory$setSwingSound(SwingSoundProfile profile);
}
