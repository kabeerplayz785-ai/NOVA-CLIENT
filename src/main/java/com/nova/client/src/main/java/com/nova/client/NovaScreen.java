package com.nova.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class NovaScreen extends Screen {

    public NovaScreen() {
        super(Text.literal("NOVA"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Modules"),
            button -> {}
        ).dimensions(centerX - 100, centerY - 10, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Settings"),
            button -> {}
        ).dimensions(centerX - 100, centerY + 20, 200, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Close"),
            button -> close()
        ).dimensions(centerX - 100, centerY + 50, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);

        context.fill(
            this.width / 2 - 150,
            this.height / 2 - 100,
            this.width / 2 + 150,
            this.height / 2 + 100,
            0xEE171722
        );

        context.drawCenteredTextWithShadow(
            textRenderer,
            "NOVA CLIENT",
            this.width / 2,
            this.height / 2 - 65,
            0xFFAA66FF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
