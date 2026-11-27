package com.inventoryrandomizer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.ItemStack;

import java.util.Random;

/**
 * Embaralha apenas os 27 slots do inventario principal (container slots 9..35).
 * A hotbar (36..44) NAO e embaralhada: ela so serve como area temporaria para
 * a troca (clique modo 2, igual a troca por teclas 1-9), e cada slot da hotbar
 * termina exatamente com o mesmo conteudo que tinha antes.
 * O servidor valida cada clique normalmente.
 */
public final class InventoryShuffler {

    private static final Random RANDOM = new Random();
    private static final int FIRST_SLOT = 9;
    private static final int COUNT = 27; // slots 9..35
    private static final int TEMP_HOTBAR = 0;

    private InventoryShuffler() {}

    public static void shuffle() {
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayerSP player = mc.thePlayer;
        if (player == null || mc.playerController == null) return;
        if (player.openContainer != player.inventoryContainer) return;
        if (player.inventory.getItemStack() != null) return; // item no cursor

        // Fisher-Yates: permutacao uniforme dos 27 slots (vazios inclusos).
        for (int i = COUNT - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);
            if (i != j) swap(mc, player, FIRST_SLOT + i, FIRST_SLOT + j);
        }
    }

    private static boolean isEmpty(EntityPlayerSP p, int slot) {
        ItemStack s = p.inventoryContainer.getSlot(slot).getStack();
        return s == null;
    }

    private static void swap(Minecraft mc, EntityPlayerSP p, int a, int b) {
        if (isEmpty(p, a) && isEmpty(p, b)) return;
        // a<->h, b<->h, a<->h  =>  a e b trocados, h restaurado.
        hotbarSwap(mc, p, a, TEMP_HOTBAR);
        hotbarSwap(mc, p, b, TEMP_HOTBAR);
        hotbarSwap(mc, p, a, TEMP_HOTBAR);
    }

    private static void hotbarSwap(Minecraft mc, EntityPlayerSP p, int slot, int hotbarIndex) {
        mc.playerController.windowClick(p.inventoryContainer.windowId, slot, hotbarIndex, 2, p);
    }
}
