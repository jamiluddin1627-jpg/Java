package data_type;

public class Scope {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=10;
		
		if(x==10) {
			int y=20;
			System.out.println("X: "+x+" Y: "+y);
			x = y*2;
		}
		//y=20;
		System.out.println("X: "+x);
		
	}

}
