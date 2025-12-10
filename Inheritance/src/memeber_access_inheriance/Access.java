package memeber_access_inheriance;

public class Access {

	public static void main(String[] args) {
	// A superOb = new A();
	 B subOb = new B();
	 subOb.showij(10, 20);
	 subOb.sum();
	 System.out.println("Total is : "+subOb.total);
	}

}
