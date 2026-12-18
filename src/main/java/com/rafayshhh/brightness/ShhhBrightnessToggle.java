package com.rafayshhh.brightness;

import com.rafayshhh.brightness.client.BrightnessHandler;
import com.rafayshhh.brightness.client.command.CommandShhh;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.event.FMLInitializationEvent;

@Mod(
        modid = ShhhBrightnessToggle.MODID,
        name = ShhhBrightnessToggle.NAME,
        version = ShhhBrightnessToggle.VERSION,
        acceptedMinecraftVersions = "[1.7.10]",
        acceptableRemoteVersions = "*",
        guiFactory = "com.rafayshhh.brightness.client.gui.ShhhGuiFactory"
)
public class ShhhBrightnessToggle {
    public static final String MODID = "shhh-brightness-toggle";
    public static final String NAME = "Shhh Brightness Toggle";
    public static final String VERSION = "1.0.0+mc1.7.10-forge";

    @EventHandler
    public void init(FMLInitializationEvent event) {
        if (!event.getSide().isClient()) return;
        BrightnessHandler.init();
        BrightnessHandler handler = new BrightnessHandler();
        MinecraftForge.EVENT_BUS.register(handler);
        FMLCommonHandler.instance().bus().register(handler);
        ClientCommandHandler.instance.registerCommand(new CommandShhh());
        System.out.println("[Shhh Brightness Toggle] Initialized for Minecraft 1.7.10 (Forge).");
    }
}
