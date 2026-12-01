package dev.syfe.auditory.sound;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

public record SwingSoundProfile(Holder<SoundEvent> sound, float volume, float pitchBase, float pitchRange) {
}
