package Scope_Of_Variable;

public class LifeTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x;
		for(x=0;x<3;x++) {
			int y=-1;
			System.out.println("Y is: "+y);
			y=100;
			System.out.println("Y is: "+y);
		}

	}

}
