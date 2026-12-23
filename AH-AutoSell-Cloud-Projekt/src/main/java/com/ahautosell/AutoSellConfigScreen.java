package com.ahautosell;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class AutoSellConfigScreen extends Screen {
    private EditBox priceField;
    private AutoSellConfig config;

    public AutoSellConfigScreen() {
        super(Component.literal("AH AutoSell"));
    }

    @Override
    protected void init() {
        config = AutoSellConfig.load();

        int center = this.width / 2;
        int top = this.height / 2 - 65;

        this.addRenderableWidget(Button.builder(
                Component.literal(config.enabled ? "Status: AKTIVIERT" : "Status: DEAKTIVIERT"),
                button -> {
                    config.enabled = !config.enabled;
                    config.save();
                    button.setMessage(Component.literal(
                            config.enabled ? "Status: AKTIVIERT" : "Status: DEAKTIVIERT"));
                }).bounds(center - 100, top, 200, 20).build());

        priceField = new EditBox(this.font, center - 100, top + 30, 200, 20,
                Component.literal("Verkaufspreis"));
        priceField.setHint(Component.literal("Preis, z. B. 5000"));
        priceField.setValue(Integer.toString(config.price));
        priceField.setFilter(value -> value.isEmpty() || value.matches("\\d{0,10}"));
        this.addRenderableWidget(priceField);

        this.addRenderableWidget(Button.builder(Component.literal("Speichern"),
                button -> {
                    try {
                        int price = Integer.parseInt(priceField.getValue());
                        if (price > 0) {
                            config.price = price;
                            config.save();
                            this.onClose();
                        }
                    } catch (NumberFormatException ignored) {
                        // Leave the screen open if the field is empty or invalid.
                    }
                }).bounds(center - 100, top + 60, 98, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Schließen"),
                button -> this.onClose()).bounds(center + 2, top + 60, 98, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, "Mausrad drücken = verkaufen",
                this.width / 2, this.height / 2 + 25, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "F6 = dieses Menü öffnen",
                this.width / 2, this.height / 2 + 40, 0xAAAAAA);
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(null);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
