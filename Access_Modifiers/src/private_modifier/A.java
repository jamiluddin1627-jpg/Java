package private_modifier;
public class A{
	int a;
	int b;
	public A(int k, int l) {
		a=k;
		b=l;
	}
	public void add() {
		int c= a+b;
		System.out.println("Addition="+ c);
	}
	public static void main(String[] args) {
		A obj= new A(10,20);
		obj.add();
	}
}
