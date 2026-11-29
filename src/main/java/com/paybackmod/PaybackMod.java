package com.paybackmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;
import net.minecraft.ChatFormatting;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PaybackMod implements ClientModInitializer {
    private static final Pattern PAY_PATTERN = Pattern.compile(
        "([a-zA-Z0-9_]+)\\s+paid\\s+you\\s+.*?([0-9,]+(?:\\.[0-9]+)?)",
        Pattern.CASE_INSENSITIVE
    );

    @Override
    public void onInitializeClient() {
        ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
            if (overlay) return;

            Matcher matcher = PAY_PATTERN.matcher(message.getString());
            if (!matcher.find()) return;

            String username = matcher.group(1);
            String amountText = matcher.group(2).replace(",", "");
            try {
                double received = Double.parseDouble(amountText);
                long payback = Math.round(received * 0.98);
                if (payback <= 0) return;

                String command = "/pay " + username + " " + payback;
                Style style = Style.EMPTY
                    .withColor(ChatFormatting.GREEN)
                    .withClickEvent(new ClickEvent.RunCommand(command))
                    .withHoverEvent(new HoverEvent.ShowText(
                        Component.literal("Click to pay back " + payback)
                    ));

                Component button = Component.literal(" [Pay back " + payback + "]")
                    .setStyle(style);
                Minecraft.getInstance().gui.hud.getChat().addClientSystemMessage(button);
            } catch (NumberFormatException ignored) {
                // Ignore payment messages that do not contain a parseable amount.
            }
        });
    }
}
