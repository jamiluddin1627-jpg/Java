package ArrayList_Pack;

import java.util.*;

public class ArrayListExample3 {

	public static void main(String[] args) {

		ArrayList<Integer> list = new  ArrayList<>();
		list.add(5);
		list.add(4);
		list.add(3);
		list.add(2);
		list.add(1);
		System.out.println();
		Iterator<Integer> it =  list.iterator();
        while(it.hasNext()) {
        	System.out.println(it.next());
        }
	}

}
