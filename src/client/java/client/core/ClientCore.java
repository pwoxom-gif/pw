package client.core;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class ClientCore implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Modules modules = new Modules(FabricLoader.getInstance().getConfigDir().resolve("client_core.properties"));
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("client_core", "main"));
        KeyMapping menu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.client_core.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (menu.consumeClick()) mc.setScreen(new MenuScreen(modules));
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("client_core", "hud"),
                (graphics, delta) -> Hud.draw(graphics, modules));
    }
}
