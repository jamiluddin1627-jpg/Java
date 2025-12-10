package Exception_handling;

public class ExceptionDemo {

	public static void main(String[] args) {
 try {
	 int x = 10;
		int y = 0;
		int result = x / y;
		System.out.println("Result: " + result);

		int add = x + y;
		System.out.println("Add: " + add);
 }catch(Exception e) {
	 System.out.println("Exception: "+e);
 }finally {
	    int x = 10;
		int y = 0;
        int add = x + y;
		System.out.println("Add: " + add);
 }
	}
}
