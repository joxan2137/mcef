/*
 *     MCEF (Minecraft Chromium Embedded Framework)
 *     Copyright (C) 2023 CinemaMod Group
 *
 *     This library is free software; you can redistribute it and/or
 *     modify it under the terms of the GNU Lesser General Public
 *     License as published by the Free Software Foundation; either
 *     version 2.1 of the License, or (at your option) any later version.
 *
 *     This library is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU
 *     Lesser General Public License for more details.
 *
 *     You should have received a copy of the GNU Lesser General Public
 *     License along with this library; if not, write to the Free Software
 *     Foundation, Inc., 51 Franklin Street, Fifth Floor, Boston, MA  02110-1301
 *     USA
 */

package com.cinemamod.mcef.internal;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class MCEFDownloaderMenu extends Screen {
    private final Screen menu;

    public MCEFDownloaderMenu(Screen menu) {
        super(Component.literal("MCEF is downloading required libraries..."));
        this.menu = menu;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int cx = width / 2;
        int cy = height / 2;

        int progressBarHeight = 14;
        int progressBarWidth = width / 3;

        int barX = cx - progressBarWidth / 2;
        int barY = cy - progressBarHeight / 2;

        /* Draw Progress Bar */
        graphics.fill(barX, barY, barX + progressBarWidth, barY + progressBarHeight, -1);
        graphics.fill(barX + 2, barY + 2, barX + progressBarWidth - 2, barY + progressBarHeight - 2, -16777215);
        graphics.fill(barX + 4, barY + 4,
                barX + (int) ((progressBarWidth - 4) * MCEFDownloadListener.INSTANCE.getProgress()),
                barY + progressBarHeight - 4, -1);

        String[] text = new String[]{
                MCEFDownloadListener.INSTANCE.getTask(),
                Math.round(MCEFDownloadListener.INSTANCE.getProgress() * 100) + "%",
        };

        /* Draw Text */
        int oSet = ((font.lineHeight / 2) + ((font.lineHeight + 2) * (text.length + 2))) + 4;
        int textY = cy - oSet;

        // draw menu name
        String titleStr = ChatFormatting.GOLD + title.getString();
        graphics.drawString(font, titleStr, cx - font.width(title.getString()) / 2, textY, 0xFFFFFF);
        textY += font.lineHeight + 2;

        // draw text
        for (int i = 0; i < text.length; i++) {
            if (i == 1) textY += font.lineHeight + 2;
            textY += font.lineHeight + 2;
            graphics.drawString(font, text[i], cx - font.width(text[i]) / 2, textY, 0xFFFFFF);
        }

        // TODO: if listener.isFailed(), draw some "Failed to initialize MCEF" text with an "OK" button to proceed
    }

    @Override
    public void tick() {
        if (MCEFDownloadListener.INSTANCE.isDone() || MCEFDownloadListener.INSTANCE.isFailed()) {
            onClose();
            Minecraft.getInstance().setScreen(menu);
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
