package com.simpleskybox;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.event.world.WorldEvent;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

@Mod(modid = simpleskybox.MODID, name = simpleskybox.NAME, version = simpleskybox.VERSION, clientSideOnly = true)
@Mod.EventBusSubscriber
public class simpleskybox {

    public static final String MODID = "simpleskybox";
    public static final String NAME = "Simple Skybox";
    public static final String VERSION = "1.0.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // 创建配置文件夹，如果它不存在的话
        Path configPath = event.getModConfigurationDirectory().toPath().resolve(MODID);
        try {
            Files.createDirectories(configPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SubscribeEvent
    public static void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld().isRemote) { // 仅在客户端执行
            WorldClient world = (WorldClient) event.getWorld();

            // 获取维度的数字ID
            int dimensionId = world.provider.getDimension();
            String folderName = String.valueOf(dimensionId);

            // 构建天空盒文件夹的完整路径
            File configDir = new File(Minecraft.getMinecraft().mcDataDir, "config");
            File skyboxDir = new File(configDir, MODID);
            File dimensionDir = new File(skyboxDir, folderName);

            if (dimensionDir.isDirectory()) {
                // System.out.println("simpleskybox: Found custom skybox for dimension " + dimensionId);
                world.provider.setSkyRenderer(new ConfigSkyboxRenderer(dimensionDir));
            } else {
                world.provider.setSkyRenderer(null);
            }
        }
    }
}