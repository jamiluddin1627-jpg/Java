package interfaces;

public class TestIface {

	public static void main(String[] args) {
		 Client c = new Client();
	     c.callback(10);
		 System.out.println("Callback called with "+ c.callback(10));
		 c.sum(10,90);
		 System.out.println("Sum: "+ c.sum(10,90));
	}

}
 