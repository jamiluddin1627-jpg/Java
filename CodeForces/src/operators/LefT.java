package operators;

public class LefT {
      public String left_two(String str) {
    	  return str.substring(2).concat(str.substring(0,2));
      }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	   String st = "Hello";
       LefT obj = new LefT();
       obj.left_two(st);
       String result = obj.left_two(st);
       System.out.println(result);
	}

}
