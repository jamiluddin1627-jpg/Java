package pack;

public class Area extends Number {
	
	public Area(int a, int b){
		super(a,b);
	}
  public void area() {
	  int ar = a*b;
	  System.out.println("Area: "+ar);
  }
}
