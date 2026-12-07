public class Arena implements Building {

	// Instance variables
	private String color;
	private double length;
	private double width;
	private String buildingType;

	// Constructor
	public Arena(String color, double length, double width) {
		this.color = color;
		this.length = length;
		this.width = width;
		this.buildingType = "Arena";
	}

	@Override
	public void setSize(double length, double width) {
		this.length = length;
		this.width = width;
	}
	@Override
	public void setBuildingType(String type) {
		this.buildingType = type;
	}
	@Override
	public void setColor(String color) {
		this.color = color;
	}


	@Override
	public double getLength() {
		return length;
	}
	@Override
	public double getWidth() {
		return width;
	}
	@Override
	public String getColor() {
		return color;
	}
	@Override
	public String getBuildingType() {
		return buildingType;
	}

	@Override
	public String toString() {
		return "Building Type: " + buildingType + ", Color: " + color + ", Length: " + length + ", Width: " + width;
	}

}