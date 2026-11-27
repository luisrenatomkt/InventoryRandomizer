package com.inventoryrandomizer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

@Mod(modid = InventoryRandomizer.MODID,
     name = "Inventory Randomizer",
     version = "1.0.0",
     clientSideOnly = true,
     acceptedMinecraftVersions = "[1.8.9]")
public class InventoryRandomizer {

    public static final String MODID = "inventoryrandomizer";

    private static KeyBinding randomizeKey;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        randomizeKey = new KeyBinding("Randomize Inventory", Keyboard.KEY_R, "Inventory Randomizer");
        ClientRegistry.registerKeyBinding(randomizeKey);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onKeyboard(GuiScreenEvent.KeyboardInputEvent.Post event) {
        if (!(event.gui instanceof GuiInventory)) return;
        if (Minecraft.getMinecraft().currentScreen != event.gui) return;
        if (!Keyboard.getEventKeyState() || Keyboard.isRepeatEvent()) return;
        if (Keyboard.getEventKey() != randomizeKey.getKeyCode()) return;
        InventoryShuffler.shuffle();
    }

    // Permite tambem atribuir um botao do mouse a funcao.
    @SubscribeEvent
    public void onMouse(GuiScreenEvent.MouseInputEvent.Post event) {
        if (!(event.gui instanceof GuiInventory)) return;
        if (Minecraft.getMinecraft().currentScreen != event.gui) return;
        if (!Mouse.getEventButtonState()) return;
        int button = Mouse.getEventButton();
        if (button < 0 || button - 100 != randomizeKey.getKeyCode()) return;
        InventoryShuffler.shuffle();
    }
}
