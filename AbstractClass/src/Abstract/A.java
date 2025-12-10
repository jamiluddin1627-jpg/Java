package Abstract;

public abstract class A {
	int i;
	int j;
	A(int a, int b){
		i = a;
		j = b;
	}
  public void sum() {
	  int sum;
	  sum = i + j;
	  System.out.println("Sum: "+sum);
  }
  public abstract void mul();
}
