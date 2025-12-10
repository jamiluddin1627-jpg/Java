package runtime_polymorphism;

public class FindAreas {

	public static void main(String[] args) {
		Figure f = new Figure(10,10);
		Rectangle r = new Rectangle(9,5);
		Triangle t = new Triangle(10,8);
		
		Figure figureref;
		
		figureref = r;
		System.out.println("Area is "+figureref.area());
		
		figureref = t;
		System.out.println("Area is "+figureref.area());
		
		figureref = f;
		System.out.println("Area is "+figureref.area());
		
		

	}

}
