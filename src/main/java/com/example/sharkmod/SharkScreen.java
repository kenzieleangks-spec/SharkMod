package com.example.sharkmod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class SharkScreen extends Screen {
    private static final int BG = 0xCC0A1A33;
    private static final int PANEL = 0xFF12284D;
    private static final int ACCENT = 0xFF3A7BD5;

    public SharkScreen() {
        super(Text.literal("SharkMod"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, BG);

        int pw = 240;
        int ph = 100;
        int px = this.width / 2 - pw / 2;
        int py = this.height / 2 - ph / 2;
        context.fill(px, py, px + pw, py + ph, PANEL);
        context.fill(px, py, px + pw, py + 2, ACCENT);

        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("SharkMod"), this.width / 2, py + 10, 0xFFFFFF);
        int fps = MinecraftClient.getInstance().getCurrentFps();
        context.drawTextWithShadow(this.textRenderer, Text.literal("FPS: " + fps), px + 10, py + 35, 0xFFFFFF);
        context.drawTextWithShadow(this.textRenderer, Text.literal("Tekan Shift kanan untuk menutup"), px + 10, py + 55, 0xAAAAAA);

        super.render(context, mouseX, mouseY, delta);
    }
}
