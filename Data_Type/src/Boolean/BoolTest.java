package Boolean;

public class BoolTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    boolean b;
    b = false;
    System.out.println("b is "+b);
    b = true;
    System.out.println("b is "+b);
    if(b) System.out.println("Executed");// a boolean value can control the if statement.
    b = false;
    if(b) System.out.println("Not Executed");
    System.out.println("10>9 is "+(10>9));// outcome of relation operator is a boolean value.
    
	}

}
