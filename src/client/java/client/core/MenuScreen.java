package client.core;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

final class MenuScreen extends Screen {
    private final Modules modules;

    MenuScreen(Modules modules) {
        super(Component.literal("Модули"));
        this.modules = modules;
    }

    @Override
    protected void init() {
        int y = height / 4;
        for (Modules.Module m : Modules.Module.values()) {
            addRenderableWidget(Button.builder(label(m), b -> {
                modules.toggle(m);
                b.setMessage(label(m));
            }).bounds(width / 2 - 120, y, 240, 20).build());
            y += 24;
        }
    }

    private Component label(Modules.Module m) {
        return Component.literal(m.title + ": " + (modules.isOn(m) ? "вкл" : "выкл"));
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
