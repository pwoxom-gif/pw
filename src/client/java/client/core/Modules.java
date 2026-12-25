package client.core;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.Properties;
import java.util.Set;

/** Module registry and saved on/off state. No Minecraft dependencies. */
public final class Modules {
    public enum Module {
        FPS("Счётчик FPS"),
        COORDS("Координаты и пересчёт в Незер"),
        DURABILITY("Прочность предмета в руке");

        public final String title;
        Module(String title) { this.title = title; }
    }

    private final Set<Module> enabled = EnumSet.allOf(Module.class);
    private final Path file;

    public Modules(Path file) {
        this.file = file;
        if (!Files.exists(file)) return;
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            p.load(r);
        } catch (IOException | IllegalArgumentException e) {
            return; // damaged settings: keep defaults
        }
        for (Module m : Module.values()) {
            if ("false".equals(p.getProperty(m.name()))) enabled.remove(m);
        }
    }

    public boolean isOn(Module m) { return enabled.contains(m); }

    public void toggle(Module m) {
        if (!enabled.remove(m)) enabled.add(m);
        Properties p = new Properties();
        for (Module x : Module.values()) p.setProperty(x.name(), String.valueOf(isOn(x)));
        try (Writer w = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            p.store(w, null);
        } catch (IOException e) {
            System.err.println("Cannot save settings: " + e.getMessage());
        }
    }
}
