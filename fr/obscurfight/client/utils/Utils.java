package fr.obscurfight.client.utils;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.List;
import java.util.Random;

import net.jafama.FastMath;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.*;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import com.google.common.collect.Lists;

import fr.obscurfight.client.resources.Resource;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ResourceLocation;

public class Utils {
	
	private static String LINE = color("&8&m------------------------");
	public static Minecraft minecraft = Minecraft.getMinecraft();
	private static @Getter int mouseX, mouseY;
	
	public static void setMousePositions(int posX, int posY) {
		mouseX = posX;
		mouseY = posY;
	}
	
	public static void sendMessage(EntityPlayer player, String message) {
		player.addChatMessage(new ChatComponentText(Utils.color(message)));
	} 

	public static void sendChatMessage(String message) {
		minecraft.thePlayer.sendChatMessage(message);
	}
	
	public static boolean isEmpty(String value) {
		return value.contains(" ") || value.isEmpty();
	}
	
	public static void deleteFile(File file) {
		if(file.exists()) {
			file.delete();
		}
	}

	public static int getListWidth(List<String> lines) {
		int width = 0;
		for(String line : lines) {
			int lineWidth = getStringWidth(line);
			if(lineWidth > width) {
				width = lineWidth;
			}
		}
		return width;
	}
	
	public static String toStringOnOff(boolean value) {
		return color(value ? "&aON" : "&4OFF");
	}
	
	public static String toStringYesNo(boolean value) {
		return color(value ? "&aOui" : "&4Non");
	}

	public static void setGlColor(int color) {
		float alpha = (float) (color >> 24 & 255) / 255.0F;
		setGlColor(color, alpha);
	}

	public static List<Potion> getNegativePotions() {
		List<Potion> effects = Lists.newArrayList();
		effects.add(Potion.blindness);
		effects.add(Potion.confusion);
		effects.add(Potion.digSlowdown);
		effects.add(Potion.hunger);
		effects.add(Potion.moveSlowdown);
		effects.add(Potion.poison);
		effects.add(Potion.weakness);
		effects.add(Potion.wither);
		return effects;
	}

	public static void setGlColor(int color, float transparency) {
		float red = (float) (color >> 16 & 255) / 255.0F;
		float blue = (float) (color >> 8 & 255) / 255.0F;
		float green = (float) (color & 255) / 255.0F;
		GL11.glColor4f(red, blue, green, transparency);
	}

	public static List<String> truncateText(String text, int maxLength) {
		String[] split = text.split(" ");
		List<String> result = Lists.newArrayListWithCapacity(split.length);
		String sentence = "";

		for (String word : split) {
			if (((sentence.length() + word.length()) + 1) >= maxLength) {
				result.add(sentence);
				sentence = "";
			}
			sentence += word + " ";
		}
		result.add(sentence);
		return result;
	}
	
	public static List<String> truncateText(List<String> lines, int maxLength) {
		List<String> finalLines = Lists.newArrayList();
		for(String line : lines) {
			List<String> multipliedLines = truncateText(line, maxLength);
			finalLines.addAll(multipliedLines);
		}
		return finalLines;
	}
	
	public static String color(String textToTranslate) {
		char[] b = textToTranslate.toCharArray();
		for (int i = 0; i < b.length - 1; i++) {
			if (b[i] == '&' && "0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(b[i + 1]) > -1) {
				b[i] = '\u00a7';
				b[i + 1] = Character.toLowerCase(b[i + 1]);
			}
		}
		return new String(b);
	}

	public static String ellipsis(final String text, int length) {
		length += FastMath.ceil(text.replaceAll("[^iIl]", "").length() / 2.0d);

		if (text.length() > length) {
			return text.substring(0, length - 3) + "...";
		}

		return text;
	}
	
	public static void closeCurrentScreen() {
		minecraft.displayGuiScreen((GuiScreen) null);
	}

	public static void displayScreen(GuiScreen screen) {
		minecraft.displayGuiScreen(screen);
	}
	    
	public static int getStringWidth(String value) {
		return minecraft.fontRendererObj.getStringWidth(color(value));
	}

	public static void displayString(String value, int posX, int posY) {
		 minecraft.fontRendererObj.drawStringWithShadow(color(value), posX, posY, Colors.WHITE.getDarkValue());
	}
		
	public static int randomInt(int min, int max) {
		Random random = new Random();
		int range = max - min + 1;
		int randomNum = random.nextInt(range) + min;
		return randomNum;
	}
	
	public static void createBrowserConnection(String adress) {
		URI connection = URI.create(adress);
		try {
			Desktop.getDesktop().browse(connection);
		} catch (IOException exception) {
			exception.printStackTrace();
		}
	}
	
	public String getContent(String url) {
		try {
			URL website = new URL(url);
			HttpURLConnection connection = (HttpURLConnection) website.openConnection();
			BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
			String retu = reader.readLine();
			reader.close();
			return retu;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public static void setTexture(ResourceLocation resource) {
		minecraft.getTextureManager().bindTexture(resource);
	}

	public static void displayIcon(int color, Resource type, int posX, int posY, int width, int height) {
		setGlColor(color);
		displayIcon(type, posX, posY, width, height);
	}
	public static void displayIcon(int color, Resource type, int posX, int posY, double width, int height) {
		setGlColor(color);
		displayIcon(type, posX, posY, width, height);
	}

	public static void displayIcon(Resource type, int posX, int posY, int width, int height) {
		displayIcon(type.getResource(), posX, posY, width, height);
	}

	public static void displayIcon(Resource type, int posX, int posY, double width, int height) {
		displayIcon(type.getResource(), posX, posY, width, height);
	}
   
    public static void displayIcon(ResourceLocation resource, int posX, int posY, int width, int height) {
    	displayIcon(Colors.WHITE.getLightValue(), resource, posX, posY, width, height);
    }

	public static void displayIcon(ResourceLocation resource, int posX, int posY, double width, int height) {
		displayIcon(Colors.WHITE.getLightValue(), resource, posX, posY, width, height);
	}

    
    public static void displayIcon(int color, ResourceLocation resource, int posX, int posY, int width, int height) {
    	setGlColor(color);
    	GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);	
	  	setTexture(resource);
    	displayImageSized(posX, posY, 0, 0, width, height);
    	GL11.glDisable(GL11.GL_BLEND);
    }

	public static void displayIcon(int color, ResourceLocation resource, int posX, int posY, double width, int height) {
		setGlColor(color);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		setTexture(resource);
		displayImageSized(posX, posY, 0, 0, (float) width, height);
		GL11.glDisable(GL11.GL_BLEND);
	}
    
	public static void displayImageSized(float posX, float posY, int u, int v, float width, float height) {
		float scaledX = 1.0F / width;
		float scaledY = 1.0F / height;
		Tessellator tessellator = Tessellator.getInstance();
		WorldRenderer worldrenderer = tessellator.getWorldRenderer();
		worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
		worldrenderer.pos((posX + 0), (posY + height), Gui.zLevel).tex(((float)(u + 0) * scaledX), ((v + height) * scaledY)).endVertex();
		worldrenderer.pos((posX + width), (posY + height), Gui.zLevel).tex(((u + width) * scaledX), ((v + height) * scaledY)).endVertex();
		worldrenderer.pos((posX + width), (posY + 0), Gui.zLevel).tex(((u + width) * scaledX), ((float)(v + 0) * scaledY)).endVertex();
		worldrenderer.pos((posX + 0), (posY + 0), Gui.zLevel).tex(((float)(u + 0) * scaledX), ((float)(v + 0) * scaledY)).endVertex();
		tessellator.draw();
	}
	
	public static void displayGradientColor(int posX, int posY, int width, int height, int firstColor, int secondColor) {
		float firstAlpha = (float) (firstColor >> 24 & 255) / 255.0F;
		float firstRed = (float) (firstColor >> 16 & 255) / 255.0F;
		float firstBlue = (float) (firstColor >> 8 & 255) / 255.0F;
		float firstGreen = (float) (firstColor & 255) / 255.0F;
		float secondAlpha = (float) (secondColor >> 24 & 255) / 255.0F;
		float secondRed = (float) (secondColor >> 16 & 255) / 255.0F;
		float secondBlue = (float) (secondColor >> 8 & 255) / 255.0F;
		float secondGreen = (float) (secondColor & 255) / 255.0F;
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		GL11.glShadeModel(GL11.GL_SMOOTH);
		Tessellator tessellator = Tessellator.getInstance();
		WorldRenderer worldRenderer = tessellator.getWorldRenderer();
		worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
		worldRenderer.color(firstRed, firstBlue, firstGreen, firstAlpha);
		worldRenderer.pos(width, posY, 0);
		worldRenderer.pos(posX, posY, 0);
		worldRenderer.color(secondRed, secondBlue, secondGreen, secondAlpha);
		worldRenderer.pos(posX, height, 0);
		worldRenderer.pos(width, height, 0);
		tessellator.draw();
		GL11.glShadeModel(GL11.GL_FLAT);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
	}

	public static void displayBlockRect(int posX, int posY, int width, int height, Colors color, boolean borders, float transparency) {
		
		int var5;

		if (posX < width) {
			var5 = posX;
			posX = width;
			width = var5;
		}

		if (posY < height) {
			var5 = posY;
			posY = height;
			height = var5;
		}		

		Tessellator tess = Tessellator.getInstance();
		WorldRenderer worldRenderer = tess.getWorldRenderer();

		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		
		// Background
		setGlColor(color.getLightValue(), transparency);
		float f = 0.00390625F;
		float f1 = 0.00390625F;
		worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
		worldRenderer.pos((posX + 0), (posY + height), Gui.zLevel).tex(((float)(width + 0) * f), ((float)(height + height) * f1)).endVertex();
		worldRenderer.pos((posX + width), (posY + height), Gui.zLevel).tex(((float)(width + width) * f), ((float)(height + height) * f1)).endVertex();
		worldRenderer.pos((posX + width), (posY + 0), Gui.zLevel).tex(((float)(width + width) * f), ((float)(height + 0) * f1)).endVertex();
		worldRenderer.pos((posX + 0), (posY + 0), Gui.zLevel).tex(((float)(width + 0) * f), ((float)(height + 0) * f1)).endVertex();
		tess.draw();
		GL11.glDisable(GL11.GL_BLEND);
		
		// Bordures
		if(borders) {
			GL11.glColor4f(0.0F, 0.0F, 0.0F, transparency);
			worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
			worldRenderer.pos((double) posX + 1, height, 0.1D);
			worldRenderer.pos(posX, height, 0.1D);
			worldRenderer.pos(posX, posY, 0.1D);
			worldRenderer.pos((double) posX + 1, posY, 0.1D);
			tess.draw();

			worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
			worldRenderer.pos((double) posX + 1, posY, 0.1D);
			worldRenderer.pos(width, posY, 0.1D);
			worldRenderer.pos(width, (double) posY + 1, 0.1D);
			worldRenderer.pos((double) posX + 1, (double) posY + 1, 0.1D);
			tess.draw();

			worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
			worldRenderer.pos(posX, height, 0.1D);
			worldRenderer.pos(width, height, 0.1D);
			worldRenderer.pos(width, (double) height + 1, 0.1D);
			worldRenderer.pos(posX, (double) height + 1, 0.1D);
			tess.draw();

			worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
			worldRenderer.pos((double) width + 1, height, 0.1D);
			worldRenderer.pos(width, height, 0.1D);
			worldRenderer.pos(width, posY, 0.1D);
			worldRenderer.pos((double) width + 1, posY, 0.1D);
			tess.draw();
		}
		displayGradientColor(posX, posY, width, height, Integer.MIN_VALUE, 0);
		
		GL11.glEnable(GL11.GL_TEXTURE_2D);
	}
}
