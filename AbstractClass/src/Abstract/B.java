package Abstract;

public class B extends A {

	B(int a, int b) {
	  super(a, b);
		 
	}

	@Override
	public void mul() {
		int mul = i*j;
		 System.out.println("Mul: "+mul);
	}

}
