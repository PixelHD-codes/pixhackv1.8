package com.example.pixhack;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PixHackScreen extends Screen {
    public PixHackScreen() {
        super(Text.literal("PIX HACK v1.8"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int top = this.height / 2 - 134;
        int w = 236;
        int half = 116;

        // ==========================================
        // 1. ECHTES X-RAY & OP-SUCHT RADAR
        // ==========================================
        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Visual X-Ray [X]: " + (PixHackClient.visualXrayEnabled ? "§bAN" : "§7AUS")),
            btn -> {
                PixHackClient.toggleVisualXray();
                btn.setMessage(Text.literal("Visual X-Ray [X]: " + (PixHackClient.visualXrayEnabled ? "§bAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, top, w, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Radar (48m): " + (PixHackClient.radarEnabled ? "§dAN" : "§7AUS")),
            btn -> {
                PixHackClient.radarEnabled = !PixHackClient.radarEnabled;
                btn.setMessage(Text.literal("Radar (48m): " + (PixHackClient.radarEnabled ? "§dAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, top + 24, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("OP-Sucht Filter: " + (PixHackClient.opSuchtFilter ? "§bAN" : "§7AUS")),
            btn -> {
                PixHackClient.opSuchtFilter = !PixHackClient.opSuchtFilter;
                btn.setMessage(Text.literal("OP-Sucht Filter: " + (PixHackClient.opSuchtFilter ? "§bAN" : "§7AUS")));
            }
        ).dimensions(cx + 2, top + 24, half, 20).build());

        // ==========================================
        // 2. SMART KILLAURA + SHIELD BREAK
        // ==========================================
        int kaTop = top + 62;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("KillAura: " + (PixHackClient.killAuraEnabled ? "§cAN" : "§7AUS")),
            btn -> {
                PixHackClient.killAuraEnabled = !PixHackClient.killAuraEnabled;
                btn.setMessage(Text.literal("KillAura: " + (PixHackClient.killAuraEnabled ? "§cAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, kaTop, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Smart-Stealth: " + (PixHackClient.smartAntiCheatMode ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.smartAntiCheatMode = !PixHackClient.smartAntiCheatMode;
                btn.setMessage(Text.literal("Smart-Stealth: " + (PixHackClient.smartAntiCheatMode ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx + 2, kaTop, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("ShieldBreak: " + (PixHackClient.autoShieldBreak ? "§6AN" : "§7AUS")),
            btn -> {
                PixHackClient.autoShieldBreak = !PixHackClient.autoShieldBreak;
                btn.setMessage(Text.literal("ShieldBreak: " + (PixHackClient.autoShieldBreak ? "§6AN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, kaTop + 24, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Crit: §e" + PixHackClient.getCritModeLabel()),
            btn -> {
                PixHackClient.critMode = (PixHackClient.critMode + 1) % 3;
                btn.setMessage(Text.literal("Crit: §e" + PixHackClient.getCritModeLabel()));
            }
        ).dimensions(cx + 2, kaTop + 24, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Reichweite: §a" + PixHackClient.KILLAURA_RANGES[PixHackClient.killAuraRangeIndex] + "m"),
            btn -> {
                PixHackClient.killAuraRangeIndex = (PixHackClient.killAuraRangeIndex + 1) % PixHackClient.KILLAURA_RANGES.length;
                btn.setMessage(Text.literal("Reichweite: §a" + PixHackClient.KILLAURA_RANGES[PixHackClient.killAuraRangeIndex] + "m"));
            }
        ).dimensions(cx - w / 2, kaTop + 48, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Ziel: §b" + PixHackClient.getTargetModeLabel()),
            btn -> {
                PixHackClient.killAuraTargetMode = (PixHackClient.killAuraTargetMode + 1) % 3;
                btn.setMessage(Text.literal("Ziel: §b" + PixHackClient.getTargetModeLabel()));
            }
        ).dimensions(cx + 2, kaTop + 48, half, 20).build());

        // ==========================================
        // 3. FLIEGEN (EINSTELLBAR)
        // ==========================================
        int flyTop = kaTop + 86;

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Fliegen: " + (PixHackClient.flyEnabled ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.flyEnabled = !PixHackClient.flyEnabled;
                btn.setMessage(Text.literal("Fliegen: " + (PixHackClient.flyEnabled ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx - w / 2, flyTop, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Modus: §b" + PixHackClient.getFlyModeLabel()),
            btn -> {
                PixHackClient.flyMode = (PixHackClient.flyMode + 1) % 3;
                btn.setMessage(Text.literal("Modus: §b" + PixHackClient.getFlyModeLabel()));
            }
        ).dimensions(cx + 2, flyTop, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("Tempo: §e" + PixHackClient.getFlySpeedLabel()),
            btn -> {
                PixHackClient.flySpeedIndex = (PixHackClient.flySpeedIndex + 1) % 3;
                btn.setMessage(Text.literal("Tempo: §e" + PixHackClient.getFlySpeedLabel()));
            }
        ).dimensions(cx - w / 2, flyTop + 24, half, 20).build());

        this.addDrawableChild(ButtonWidget.builder(
            Text.literal("NoFall: " + (PixHackClient.flyNoFall ? "§aAN" : "§7AUS")),
            btn -> {
                PixHackClient.flyNoFall = !PixHackClient.flyNoFall;
                btn.setMessage(Text.literal("NoFall: " + (PixHackClient.flyNoFall ? "§aAN" : "§7AUS")));
            }
        ).dimensions(cx + 2, flyTop + 24, half, 20).build());
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x88000000);
        int cx = this.width / 2;
        int top = this.height / 2 - 156;

        context.fill(cx - 132, top, cx + 132, top + 244, 0xDD12081F);
        context.drawStrokedRectangle(cx - 132, top, 264, 244, 0xFFB84DFF);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        int cx = this.width / 2;
        int top = this.height / 2 - 156;

        context.drawCenteredTextWithShadow(this.textRenderer, "§5§lPIX §d§lHACK §7v1.8 (1.21.11)", cx, top + 6, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, "§b--- Echtes Visual X-Ray & 48m Radar ---", cx, top + 16, 0xFF55FFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, "§c--- Smart KillAura & ShieldBreak ---", cx, top + 72, 0xFFFF5555);
        context.drawCenteredTextWithShadow(this.textRenderer, "§a--- Fliegen Einstellungen ---", cx, top + 158, 0xFF55FF55);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
