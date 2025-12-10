package pack;

public class Number {
	
	int a;
	int b;
	public Number(int a, int b){
		this.a = a;
		this.b = b;
	}
	public void add() {
		int sum = a+b;
		System.out.println("Sum: "+sum);
	}

}
