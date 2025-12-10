package example;

public class Override {

	public static void main(String[] args) {
		 B subOb = new B(10,20,30);
		 subOb.show("This k : ");// this calls show() in B
		 subOb.show();// this calls show() in A
	}

}
