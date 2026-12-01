package dev.syfe.auditory;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.InteractionResult;
import dev.syfe.auditory.misc.config.ModConfig;
import dev.syfe.auditory.sound.ModSoundEvents;
import dev.syfe.auditory.sound.SoundCacheManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Auditory implements ModInitializer {
	public static final String MOD_ID = "auditory";
	public static final String VERSION = "2.0.0";
	public static final String MINECRAFT = "26.3";

	public static final boolean ENDLESS_ENCORE_LOADED = FabricLoader.getInstance().isModLoaded("endlessencore");

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	private static final ConfigHolder<ModConfig> CONFIG_HOLDER = AutoConfig.register(ModConfig.class, GsonConfigSerializer::new);
	private static volatile ModConfig config = CONFIG_HOLDER.getConfig();

	@Override
	public void onInitialize() {

		// Registry:

		ModSoundEvents.registerSounds();

		SoundCacheManager.onConfigChanged();
		CONFIG_HOLDER.registerSaveListener((holder, cfg) -> {
			config = cfg;
			SoundCacheManager.onConfigChanged();
			return InteractionResult.PASS;
		});
		CONFIG_HOLDER.registerLoadListener((holder, cfg) -> {
			config = cfg;
			SoundCacheManager.onConfigChanged();
			return InteractionResult.PASS;
		});
		CommonLifecycleEvents.TAGS_LOADED.register((registries, client) -> SoundCacheManager.onTagsLoaded());

		LOGGER.info("Initialised");
	}

	public static ModConfig getConfig () {
		return config;
	}
}