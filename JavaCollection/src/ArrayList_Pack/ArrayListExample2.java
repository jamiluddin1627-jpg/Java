package ArrayList_Pack;

import java.util.*;

public class ArrayListExample2 {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(5);
		num.add(2);
		num.add(10);
		num.add(7);
		System.out.println(num);
		Collections.sort(num);
		System.out.println(num);
        Iterator<Integer> it = num.iterator();
        while(it.hasNext()) {
        	System.out.println(it.next());
        }
		num.remove(0);
		System.out.println(num);
		while(it.hasNext()) {
        	System.out.println(it.next());
        }
	}

}
