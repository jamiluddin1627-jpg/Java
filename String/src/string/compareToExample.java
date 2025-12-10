package string;

public class compareToExample {
	String s ;
	String j ;
	compareToExample(String a, String b){
		s = a;
		j = b;
	}
	public void compare() {
		System.out.println(s.compareTo(j));
		 
	}
	public static void main(String[] args) {
		 
		compareToExample ob = new compareToExample("jamil","apu");
		ob.compare();

	}

}
