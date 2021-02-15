package beepack.enums;

public enum KeyColorType {
	
	
	RED("red"),
	BLUE("blue");
	
	public int color;
	public String name;
	
	KeyColorType(String name, int color) {
		this.name = name;
		this.color = color;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setColor(int color) {
		this.color = color;
	}
	
	public int getColor() {
		return color;
	}

}
