package interface_code;

public class CalculateAndArea implements ICalculate,IArea {

	@Override
	public void square() {
		 int s = a*a;
		 System.out.println("The area of square is: "+s);
		
	}

	@Override
	public void circle() {
		double c = 3.1416*a*a;
		System.out.println("The area of circle: "+c);
	}

	@Override
	public void add() {
		 
		int add = a+b;
		System.out.println("The addition is: "+add);
	}

	@Override
	public void sub() {
		int sub = a-b;
		System.out.println("The sub is: "+sub);
		
	}

	
}
