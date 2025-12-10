package ArrayList_Pack;

import java.util.*;

public class ArrayListExample {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Jamil");
		list.add("Tanjim");
		list.add("Tasnim");
		Iterator<String> it = list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}

	}

}
