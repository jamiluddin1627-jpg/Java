package Abstract;

public class AbstractDemo {

	public static void main(String[] args) {
		// A a = new A(10,40); //can't instantiate because of abstract class
		 B b = new B(5,6);
		 b.mul();
		 b.sum();
       
	}
}