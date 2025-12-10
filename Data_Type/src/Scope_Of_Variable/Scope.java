package Scope_Of_Variable;

public class Scope {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x;
		x=10;
		if(x==10) {
			int y=20;
			System.out.println("x and y "+x+" "+y);
			x= y*20;
		}
		//y=100; Error! because the scope of y variable is within "if" block.
		// x is still known here.
		System.out.println("x is "+x);

	}

}
