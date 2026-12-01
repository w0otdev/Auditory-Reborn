package dev.syfe.auditory;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class AuditoryClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath(Auditory.MOD_ID, "category")
    );

    private static final KeyMapping reloadKey = new KeyMapping(
        "auditory.sound_reload_key", InputConstants.UNKNOWN.getValue(), CATEGORY
    );

    private static final Component RELOAD_MESSAGE = Component.translatable("auditory.sound_reload_message");

    // Reloads the sound engine when the registered keybinding is pressed

    @Override
    public void onInitializeClient() {
        KeyMappingHelper.registerKeyMapping(reloadKey);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (reloadKey.consumeClick()) {
                if (client.player != null) {
                    client.getSoundManager().reload();
                    client.gui.hud.getChat().addClientSystemMessage(RELOAD_MESSAGE);
                }
            }
        });
    }
}
