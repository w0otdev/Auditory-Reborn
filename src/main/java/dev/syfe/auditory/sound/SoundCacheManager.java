package dev.syfe.auditory.sound;

import dev.syfe.auditory.Auditory;
import dev.syfe.auditory.misc.AuditoryTags;
import dev.syfe.auditory.misc.config.ModConfig;
import dev.syfe.auditory.misc.config.options.IndividualBlockSoundsConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class SoundCacheManager {

    private static final SwingSoundProfile SWORD_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_SWORD_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile AXE_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_AXE_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile TRIDENT_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_TRIDENT_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile MACE_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_AXE_SWING_HOLDER, 0.15F, 0.6F, 0.3F);
    private static final SwingSoundProfile SPEAR_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_TRIDENT_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile PICKAXE_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_PICKAXE_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile SHOVEL_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_SHOVEL_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile HOE_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_HOE_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile SHEARS_SWING = new SwingSoundProfile(ModSoundEvents.ITEM_SHEARS_SWING_HOLDER, 0.1F, 0.8F, 0.4F);
    private static final SwingSoundProfile FIST_SWING = new SwingSoundProfile(ModSoundEvents.ENTITY_PLAYER_EMPTY_HAND_SWING_HOLDER, 0.1F, 0.8F, 0.4F);

    private static volatile boolean tagsLoaded = false;
    private static volatile SwingSoundProfile fistSwingProfile = null;

    private static Set<Block> overriddenSoundBlocks = Set.of();
    private static Set<Block> suppressedFallBlocks = Set.of();
    private static Set<Item> overriddenEatingItems = Set.of();
    private static Set<Item> overriddenSwingItems = Set.of();

    private static boolean itemClassesScanned = false;
    private static List<Item> tridentItems = List.of();
    private static List<Item> maceItems = List.of();
    private static List<Item> shearsItems = List.of();

    private SoundCacheManager() {}

    public static SwingSoundProfile getFistSwingProfile() {
        return fistSwingProfile;
    }

    public static synchronized void onTagsLoaded() {
        tagsLoaded = true;
        rebuildLocked();
    }

    public static synchronized void onConfigChanged() {
        fistSwingProfile = Auditory.getConfig().weapon_sounds.fist_swinging_sounds ? FIST_SWING : null;
        if (tagsLoaded) {
            rebuildLocked();
        }
    }

    private static void rebuildLocked() {
        ModConfig config = Auditory.getConfig();
        fistSwingProfile = config.weapon_sounds.fist_swinging_sounds ? FIST_SWING : null;

        try {
            rebuildBlockSounds(config.block_sounds.blockSoundsConfig);
            rebuildSuppressedFallBlocks();
            rebuildFoodEatingSounds();
            rebuildWeaponSwingSounds(config.weapon_sounds);
        } catch (IllegalStateException e) {
            tagsLoaded = false;
        }
    }

    private static void rebuildBlockSounds(IndividualBlockSoundsConfig cfg) {
        IdentityHashMap<Block, SoundType> next = new IdentityHashMap<>(256);
        boolean endlessEncoreMissing = !Auditory.ENDLESS_ENCORE_LOADED;

        if (cfg.bookshelf_sounds) applyBlockTag(next, AuditoryTags.BOOKSHELF_SOUNDS, SoundType.CHISELED_BOOKSHELF);
        if (cfg.pot_sounds) applyBlockTag(next, AuditoryTags.POT_SOUNDS, ModSoundEvents.SMALL_POT);
        if (cfg.gourdSounds) applyBlockTag(next, AuditoryTags.GOURD_SOUNDS, ModSoundEvents.GOURD);
        if (cfg.iceSounds) applyBlockTag(next, AuditoryTags.ICE_SOUNDS, ModSoundEvents.ICE);
        if (endlessEncoreMissing && cfg.chorusPlantSounds) applyBlockTag(next, AuditoryTags.CHORUS_PLANT_SOUNDS, ModSoundEvents.CHORUS_PLANT);
        if (endlessEncoreMissing && cfg.purpurSounds) applyBlockTag(next, AuditoryTags.PURPUR_SOUNDS, ModSoundEvents.PURPUR);
        if (cfg.mushroomSounds) {
            applyBlockTag(next, AuditoryTags.MUSHROOM_STEM_SOUNDS, SoundType.STEM);
            applyBlockTag(next, AuditoryTags.MUSHROOM_SOUNDS, SoundType.WART_BLOCK);
        }
        if (cfg.jukeboxWoodSounds) applyBlockTag(next, AuditoryTags.WOOD_SOUNDS, SoundType.WOOD);
        if (cfg.terracottaSounds) applyBlockTag(next, AuditoryTags.TERRACOTTA_SOUNDS, ModSoundEvents.TERRACOTTA);
        if (cfg.stringSounds) applyBlockTag(next, AuditoryTags.STRING_SOUNDS, SoundType.VINE);
        if (cfg.stoneOreSounds) applyBlockTag(next, AuditoryTags.STONE_ORE_SOUNDS, ModSoundEvents.STONE_ORE);
        if (cfg.stoneBrickSounds) applyBlockTag(next, AuditoryTags.STONE_BRICK_SOUNDS, ModSoundEvents.STONE_BRICKS);
        if (cfg.spawnerSounds) applyBlockTag(next, AuditoryTags.SPAWNER_SOUNDS, ModSoundEvents.SPAWNER);
        if (cfg.smallObjectSounds) applyBlockTag(next, AuditoryTags.SMALL_OBJECT_SOUNDS, ModSoundEvents.SMALL_OBJECT);
        if (endlessEncoreMissing && cfg.shulkerBoxSounds) applyBlockTag(next, AuditoryTags.SHULKER_BOX_SOUNDS, ModSoundEvents.SHULKER_BOX);
        if (cfg.redstoneWireSounds) applyBlockTag(next, AuditoryTags.SAND_SOUNDS, SoundType.SAND);
        if (cfg.rawOreBlockSounds) applyBlockTag(next, AuditoryTags.RAW_ORE_BLOCK_SOUNDS, SoundType.NETHER_GOLD_ORE);
        if (cfg.plantSounds) applyBlockTag(next, AuditoryTags.PLANT_SOUNDS, SoundType.HANGING_ROOTS);
        if (cfg.obsidianSounds) applyBlockTag(next, AuditoryTags.OBSIDIAN_SOUNDS, ModSoundEvents.OBSIDIAN);
        if (cfg.magmaSounds) applyBlockTag(next, AuditoryTags.NETHERRACK_SOUNDS, SoundType.NETHERRACK);
        if (cfg.metalSounds) applyBlockTag(next, AuditoryTags.METAL_SOUNDS, ModSoundEvents.METAL);
        if (cfg.lilyPadSounds) applyBlockTag(next, AuditoryTags.LILY_PAD_SOUNDS, ModSoundEvents.LILY_PAD);
        if (cfg.leafSounds) applyBlockTag(next, AuditoryTags.LEAF_SOUNDS, SoundType.AZALEA_LEAVES);
        if (cfg.goldSounds) applyBlockTag(next, AuditoryTags.GOLD_SOUNDS, ModSoundEvents.GOLD);
        if (cfg.dirtSounds) applyBlockTag(next, AuditoryTags.DIRT_SOUNDS, SoundType.ROOTED_DIRT);
        if (cfg.clayBrickSounds) applyBlockTag(next, AuditoryTags.CLAY_BRICK_SOUNDS, ModSoundEvents.CLAY_BRICKS);
        if (cfg.overworldStoneVariantSounds) applyBlockTag(next, AuditoryTags.BASALT_SOUNDS, SoundType.BASALT);

        for (Block prev : overriddenSoundBlocks) {
            if (!next.containsKey(prev)) {
                ((BlockSoundAccess) prev).auditory$setOverrideSoundType(null);
            }
        }
        for (Map.Entry<Block, SoundType> entry : next.entrySet()) {
            ((BlockSoundAccess) entry.getKey()).auditory$setOverrideSoundType(entry.getValue());
        }
        overriddenSoundBlocks = next.keySet();
    }

    private static void rebuildSuppressedFallBlocks() {
        Set<Block> next = Collections.newSetFromMap(new IdentityHashMap<>(32));
        addSuppressedTag(next, BlockTags.FIRE);
        addSuppressedTag(next, BlockTags.PORTALS);

        for (Block prev : suppressedFallBlocks) {
            if (!next.contains(prev)) {
                ((BlockSoundAccess) prev).auditory$setSuppressFallSound(false);
            }
        }
        for (Block block : next) {
            ((BlockSoundAccess) block).auditory$setSuppressFallSound(true);
        }
        suppressedFallBlocks = next;
    }

    private static void rebuildFoodEatingSounds() {
        IdentityHashMap<Item, SoundEvent> next = new IdentityHashMap<>(32);
        applyItemTag(next, AuditoryTags.VEGETABLE_SOUNDS, ModSoundEvents.VEGETABLE_EAT);
        applyItemTag(next, AuditoryTags.STEW_SOUNDS, ModSoundEvents.STEW_EAT);
        applyItemTag(next, AuditoryTags.CRUNCHY_FRUIT_SOUNDS, ModSoundEvents.CRUNCHY_FRUIT_EAT);
        applyItemTag(next, AuditoryTags.SOFT_FRUIT_SOUNDS, ModSoundEvents.SOFT_FRUIT_EAT);
        applyItemTag(next, AuditoryTags.DRIED_KELP_SOUNDS, ModSoundEvents.DRIED_KELP_EAT);

        for (Item prev : overriddenEatingItems) {
            if (!next.containsKey(prev)) {
                ((ItemSoundAccess) prev).auditory$setEatingSound(null);
            }
        }
        for (Map.Entry<Item, SoundEvent> entry : next.entrySet()) {
            ((ItemSoundAccess) entry.getKey()).auditory$setEatingSound(entry.getValue());
        }
        overriddenEatingItems = next.keySet();
    }

    private static void rebuildWeaponSwingSounds(ModConfig.WeaponSounds ws) {
        ensureItemClassesScanned();

        IdentityHashMap<Item, SwingSoundProfile> next = new IdentityHashMap<>(64);
        if (ws.shear_swinging_sounds) applyItemList(next, shearsItems, SHEARS_SWING);
        if (ws.hoe_swinging_sounds) applyItemTag(next, ItemTags.HOES, HOE_SWING);
        if (ws.shovel_swinging_sounds) applyItemTag(next, ItemTags.SHOVELS, SHOVEL_SWING);
        if (ws.pickaxe_swinging_sounds) applyItemTag(next, ItemTags.PICKAXES, PICKAXE_SWING);
        if (ws.spear_swinging_sounds) applyItemTag(next, ItemTags.SPEARS, SPEAR_SWING);
        if (ws.mace_swinging_sounds) applyItemList(next, maceItems, MACE_SWING);
        if (ws.trident_swinging_sounds) applyItemList(next, tridentItems, TRIDENT_SWING);
        if (ws.axe_swinging_sounds) applyItemTag(next, ItemTags.AXES, AXE_SWING);
        if (ws.sword_swinging_sounds) applyItemTag(next, ItemTags.SWORDS, SWORD_SWING);

        for (Item prev : overriddenSwingItems) {
            if (!next.containsKey(prev)) {
                ((ItemSoundAccess) prev).auditory$setSwingSound(null);
            }
        }
        for (Map.Entry<Item, SwingSoundProfile> entry : next.entrySet()) {
            ((ItemSoundAccess) entry.getKey()).auditory$setSwingSound(entry.getValue());
        }
        overriddenSwingItems = next.keySet();
    }

    private static void ensureItemClassesScanned() {
        if (itemClassesScanned) {
            return;
        }
        List<Item> tridents = new ArrayList<>(2);
        List<Item> maces = new ArrayList<>(2);
        List<Item> shears = new ArrayList<>(2);
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof TridentItem) {
                tridents.add(item);
            } else if (item instanceof MaceItem) {
                maces.add(item);
            } else if (item instanceof ShearsItem) {
                shears.add(item);
            }
        }
        tridentItems = List.copyOf(tridents);
        maceItems = List.copyOf(maces);
        shearsItems = List.copyOf(shears);
        itemClassesScanned = true;
    }

    private static void applyBlockTag(IdentityHashMap<Block, SoundType> map, TagKey<Block> tag, SoundType soundType) {
        for (Holder<Block> holder : BuiltInRegistries.BLOCK.getTagOrEmpty(tag)) {
            map.put(holder.value(), soundType);
        }
    }

    private static void addSuppressedTag(Set<Block> set, TagKey<Block> tag) {
        for (Holder<Block> holder : BuiltInRegistries.BLOCK.getTagOrEmpty(tag)) {
            set.add(holder.value());
        }
    }

    private static <V> void applyItemTag(IdentityHashMap<Item, V> map, TagKey<Item> tag, V value) {
        for (Holder<Item> holder : BuiltInRegistries.ITEM.getTagOrEmpty(tag)) {
            map.put(holder.value(), value);
        }
    }

    private static <V> void applyItemList(IdentityHashMap<Item, V> map, List<Item> items, V value) {
        for (Item item : items) {
            map.put(item, value);
        }
    }
}
