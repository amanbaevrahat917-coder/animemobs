package com.rakhat.animemobs.client;

import com.rakhat.animemobs.AnimeMobsMod;
import com.rakhat.animemobs.entity.EntityAnimeMob;
import com.rakhat.animemobs.entity.EntityCreeperChan;
import com.rakhat.animemobs.network.PacketInteract;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public class GuiDialogue extends GuiScreen {
    private final EntityAnimeMob mob;
    private String currentText;

    public GuiDialogue(EntityAnimeMob mob) {
        this.mob = mob;
        this.currentText = (mob instanceof EntityCreeperChan) ? ((EntityCreeperChan) mob).getDialogueLine() : "Привет!";
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        int cx = this.width / 2, by = this.height - 65;
        this.buttonList.add(new GuiButton(0, cx - 155, by, 100, 20, "Погладить"));
        GuiButton lapBtn = new GuiButton(1, cx - 50, by, 110, 20, mob.isSitting() ? "Встать" : "На колени (40+)");
        lapBtn.enabled = mob.getAffection() >= 40 || mob.isSitting();
        this.buttonList.add(lapBtn);
        this.buttonList.add(new GuiButton(2, cx + 65, by, 90, 20, "Закрыть"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 0) {
            AnimeMobsMod.NETWORK.sendToServer(new PacketInteract(mob.getEntityId(), 0));
            this.currentText = "М-м... приятно, спасибо!";
        } else if (button.id == 1) {
            AnimeMobsMod.NETWORK.sendToServer(new PacketInteract(mob.getEntityId(), mob.isSitting() ? 2 : 1));
            this.mc.displayGuiScreen(null);
        } else if (button.id == 2) this.mc.displayGuiScreen(null);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        int left = this.width / 2 - 170, top = this.height - 125;
        drawRect(left, top, left + 340, this.height - 35, 0xCC14141E);
        this.drawString(this.fontRenderer, mob.getCharacterName() + "  §d♥ " + mob.getAffection() + "/100", left + 12, top + 10, 0x55FF55);
        this.fontRenderer.drawSplitString(currentText, left + 12, top + 28, 316, 0xFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public boolean doesGuiPauseGame() { return false; }
}
