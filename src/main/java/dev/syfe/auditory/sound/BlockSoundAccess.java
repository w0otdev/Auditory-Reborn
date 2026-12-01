package dev.syfe.auditory.sound;

import net.minecraft.world.level.block.SoundType;

public interface BlockSoundAccess {
    SoundType auditory$getOverrideSoundType();
    void auditory$setOverrideSoundType(SoundType soundType);
    boolean auditory$isSuppressFallSound();
    void auditory$setSuppressFallSound(boolean suppress);
}
