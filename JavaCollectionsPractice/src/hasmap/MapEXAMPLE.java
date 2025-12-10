package hasmap;
import java.util.*;

public class MapEXAMPLE {

	public static void main(String[] args) {
		 HashMap<Integer,Book> map = new HashMap<Integer,Book>();
		 Book b1 = new Book(101,"AB","MR.B","BC",8);
		 Book b2 = new Book(102,"BC","MR.C","CD",9);
		 
		 map.put(1, b1);
		 map.put(2, b2);
		 
		 for(Map.Entry<Integer,Book>m: map.entrySet()) {
			 int key = m.getKey();
			 Book b = m.getValue();
			 System.out.println(key+" Detaiels:");
			 System.out.println(b.number+" "+b.name+" "+b.author+" "+b.publisher+" "+b.quantity);
			 
		 }

	}

}
