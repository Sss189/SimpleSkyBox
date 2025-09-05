package com.simpleskybox;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IRenderHandler;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;

public class ConfigSkyboxRenderer extends IRenderHandler {

    private final Minecraft mc;
    private final Map<String, ResourceLocation> textures = new HashMap<>();

    public ConfigSkyboxRenderer(File folder) {
        this.mc = Minecraft.getMinecraft();
        String[] textureNames = {"down", "front", "back", "up", "left", "right"};

        for (String name : textureNames) {
            File textureFile = new File(folder, name + ".png");
            if (textureFile.exists()) {
                try (FileInputStream fis = new FileInputStream(textureFile)) {
                    BufferedImage image = ImageIO.read(fis);
                    DynamicTexture dynamicTexture = new DynamicTexture(image);
                    ResourceLocation dynamicLocation = mc.getTextureManager().getDynamicTextureLocation(simpleskybox.MODID + "_" + name, dynamicTexture);
                    textures.put(name, dynamicLocation);
                } catch (Exception e) {
                    System.err.println("simpleskybox: Failed to load texture from " + textureFile.getAbsolutePath());
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void render(float partialTicks, WorldClient world, Minecraft mc) {
        GlStateManager.disableFog();
        GlStateManager.disableAlpha();
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.depthMask(false);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder bufferbuilder = tessellator.getBuffer();

        // 渲染六个面
        renderSide("down", bufferbuilder, tessellator, 0);
        renderSide("front", bufferbuilder, tessellator, 1);
        renderSide("back", bufferbuilder, tessellator, 2);
        renderSide("up", bufferbuilder, tessellator, 3);
        renderSide("right", bufferbuilder, tessellator, 4);
        renderSide("left", bufferbuilder, tessellator, 5);

        // Add this line to restore the correct rendering state.
        // It's a good practice to restore all the states you changed.
        GlStateManager.depthMask(true);
        GlStateManager.enableTexture2D();
        GlStateManager.enableAlpha();
        GlStateManager.disableBlend(); // Also disable blend to restore the default state
    }

    private void renderSide(String name, BufferBuilder buffer, Tessellator tessellator, int index) {
        if (!textures.containsKey(name)) return;

        mc.getTextureManager().bindTexture(textures.get(name));
        GlStateManager.pushMatrix();

        // 根据索引旋转矩阵，以绘制正确的面
        switch (index) {
            case 0: GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F); break;
            case 1: GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F); break;
            case 2: GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F); GlStateManager.rotate(180.0f, 0.0F, 1.0F, 0.0F); break;
            case 3: GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F); GlStateManager.rotate(-90.0f, 0.0F, 1.0F, 0.0F);break;
            case 4: GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F); GlStateManager.rotate(-90.0f, 0.0F, 1.0F, 0.0F); break;
            case 5: GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F); GlStateManager.rotate(90.0f, 0.0F, 1.0F, 0.0F); break;
        }

        buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
        double size = 100.0D;
        buffer.pos(-size, -size, -size).tex(0.0D, 0.0D).endVertex();
        buffer.pos(-size, -size, size).tex(0.0D, 1.0D).endVertex();
        buffer.pos(size, -size, size).tex(1.0D, 1.0D).endVertex();
        buffer.pos(size, -size, -size).tex(1.0D, 0.0D).endVertex();
        tessellator.draw();
        GlStateManager.popMatrix();
    }
}