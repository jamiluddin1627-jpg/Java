package TreeSet_Pack;

import java.util.*;

public class TreeSetExample {

	public static void main(String[] args) {
		 
		TreeSet<Integer> tree = new TreeSet<>();
		tree.add(9);
		tree.add(8);
		tree.add(7);
		Iterator<Integer> it = tree.descendingIterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println("_______________________________________");
		
		
		Iterator<Integer> jt = tree.iterator();
		while(jt.hasNext()) {
			System.out.println(jt.next());
		}

	}

}
