package string;

public class indexOfDemo {
	
	public static void main(String args[]) {
      String s = "Now is the time for all good men " + "to come to the aid of their country.";
      
      System.out.println(s);
      
      System.out.println("indexOf(t) = "+s.indexOf('t'));
      System.out.println("lastIndexOf(t) = "+s.lastIndexOf('t'));
      System.out.println("indexOf(the) = "+s.indexOf("the"));
      System.out.println("LastIndexOf(the) = "+s.lastIndexOf("the"));
      
      System.out.println("indexOf(t,10) = "+s.indexOf('t',10));
      //starting the search at 10
      System.out.println("indexOf(the,10) = "+s.indexOf("the",10));
      //starting the search at 10
      System.out.println("LastIndexOf(the,60) = "+s.lastIndexOf("the",60));
      //starting the search at 60

	}
}
