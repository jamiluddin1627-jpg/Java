package abstractp3;

public abstract class Shape {

	int height;
	int width;

	public Shape(int height, int width) {
		this.height = height;
		this.width = width;
	}

	protected abstract int calculateArea();

	protected abstract int calculatevolume();

	protected abstract int calculatePerimetre();

	public void displayArea() {

		int area = height * width;

		System.out.println("Area: " + area);

	}
}
