package operators;
import java.util.*;

public class WordCapitalization {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		char[] firstchar = new char[1];
		String S = str.substring(1);
		firstchar[0]= str.charAt(0);
		String first = new String(firstchar);
		System.out.println(first.toUpperCase().concat(S));
       
	}

}
