package HashMap_Pack;
import java.util.*;
public class HashMapExample {

	public static void main(String[] args) {
		 HashMap<Integer,String> map = new HashMap<>();
		 map.put(1, "Jamil");
		 map.put(2, "Tanjim");
		 map.put(3,"Tasnim");
		 for(Map.Entry m: map.entrySet()) {
			 System.out.println(m.getKey()+" "+m.getValue());
		 }
		 
	}

}
