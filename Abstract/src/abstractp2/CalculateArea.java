package abstractp2;

public class CalculateArea extends Area {

	@Override
	public void square() {
		 
		int a = 10;
		int s = a*a;
		System.out.println("The area of square: "+s);
		
	}

	@Override
	public void circle() {
		
		int r = 2;
		double p = 3.1416;
		double c = r*r*p;
		System.out.println("The area of circle: "+c);
		
	}

	@Override
	public void rectengle() {
		 
		int a = 5;
		int b = 10;
		int rect = a*b;
		System.out.println("The area of rectengle: "+rect);
		
		
	}

}
