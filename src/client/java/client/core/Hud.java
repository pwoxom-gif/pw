package client.core;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

final class Hud {
    static void draw(GuiGraphics g, Modules modules) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.options.hideGui) return;
        int y = 6;
        if (modules.isOn(Modules.Module.FPS)) y = line(g, mc, "FPS: " + mc.getFps(), y);
        if (modules.isOn(Modules.Module.COORDS)) {
            int x = mc.player.getBlockX(), z = mc.player.getBlockZ();
            y = line(g, mc, "XYZ: " + x + " " + mc.player.getBlockY() + " " + z
                    + " (" + mc.player.getDirection().getName() + ")", y);
            if (mc.level.dimension() == Level.OVERWORLD) {
                y = line(g, mc, "Незер: " + Math.floorDiv(x, 8) + " " + Math.floorDiv(z, 8), y);
            } else if (mc.level.dimension() == Level.NETHER) {
                y = line(g, mc, "Верхний мир: " + x * 8 + " " + z * 8, y);
            }
        }
        ItemStack held = mc.player.getMainHandItem();
        if (modules.isOn(Modules.Module.DURABILITY) && held.isDamageableItem()) {
            line(g, mc, "Прочность: " + (held.getMaxDamage() - held.getDamageValue()) + "/" + held.getMaxDamage(), y);
        }
    }

    private static int line(GuiGraphics g, Minecraft mc, String text, int y) {
        g.drawString(mc.font, text, 6, y, 0xFFFFFFFF);
        return y + 11;
    }
}
