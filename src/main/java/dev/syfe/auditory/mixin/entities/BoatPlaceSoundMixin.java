package dev.syfe.auditory.mixin.entities;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import dev.syfe.auditory.Auditory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Plays a sound whenever a boat is placed

@Mixin(BoatItem.class)
public abstract class BoatPlaceSoundMixin extends Item {

    public BoatPlaceSoundMixin(Properties properties) {
        super(properties);
    }

    // Only need one local, so it's easier and more stable to use ModifyVariable instead of Inject with LocalCapture
    @ModifyVariable(method = "use",
        at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/Holder;Lnet/minecraft/world/phys/Vec3;)V",
            shift = Shift.AFTER
        )
    )
    private AbstractBoat auditory_placeSound(AbstractBoat boat, Level level, Player player, InteractionHand interactionHand) {
        if (Auditory.getConfig().item_sounds.boat_sounds) {
            if (boat.getType() == EntityTypes.BAMBOO_RAFT || boat.getType() == EntityTypes.BAMBOO_CHEST_RAFT) {
                level.playSound(null, boat, SoundEvents.BAMBOO_WOOD_PLACE, SoundSource.BLOCKS, 1.0f, 0.8f + level.getRandom().nextFloat() * 0.4F);
            }
            else if (boat.getType() == EntityTypes.CHERRY_BOAT || boat.getType() == EntityTypes.CHERRY_CHEST_BOAT) {
                level.playSound(null, boat, SoundEvents.CHERRY_WOOD_PLACE, SoundSource.BLOCKS, 1.0f, 0.8f + level.getRandom().nextFloat() * 0.4F);
            }
            else {
                level.playSound(null, boat, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1.0f, 0.8f + level.getRandom().nextFloat() * 0.4F);
            }
        }
        return boat;
    }
}
