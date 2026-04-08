package fr.obscurfight.client.utils;

import java.awt.Color;

import lombok.Getter;

@Getter
public enum Colors {

	GRAY(new Color(48,48,48), new Color(27,26,26)), 
	ORANGE(new Color(255,176,60), new Color(192,110,31)),
	BLUE(new Color(0,166,255), new Color(0, 79, 152)),
	WHITE(new Color(254, 254, 254), new Color(207,186,165)), 
	RED(new Color(212, 58, 68), new Color(199, 66, 75)),
	BLACK(new Color(48,48,48), new Color(27,26,26)),
	
	LIGHT_GRAY(new Color(204,209,217), new Color(170,178,189)), 
	CYAN(new Color(29, 205, 207), new Color(95, 246, 247)),
	ROCK(new Color(103, 83, 70), new Color(212, 201, 170)),
	BROWN(new Color(167, 94, 75), new Color(227, 187, 139)),
	LIGHT_GREEN(new Color(149, 199, 60), new Color(212, 232, 85));
	
	private int lightValue, darkValue;
	
	Colors(Color lightValue, Color darkValue) {
		this.lightValue = lightValue.getRGB();
		this.darkValue = darkValue.getRGB();
	}
	
	public int getLightValue() {
		return lightValue;
	}

	public int getDarkValue() {
		return darkValue;
	}
}
