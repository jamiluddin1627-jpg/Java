package arraylist;
import java.util.*;

public class SortArrayList {
	public static void main(String args[]) {
		
	ArrayList<String>list = new ArrayList<String> ();
	
	list.add("Mango");
	list.add("Apple");
	list.add("Banana");
	list.add("Grapes");
	Collections.sort(list);
	Iterator it = list.iterator();
	while(it.hasNext()) {
	System.out.println(it.next());
	}
	System.out.println();
	System.out.println("Sorting numbers: ");
    ArrayList<Integer>list1 = new ArrayList<Integer> ();
	
	list1.add(21);
	list1.add( 11);
	list1.add(51);
	list1.add(1);
	Collections.sort(list1);
	for(Integer number: list1) {
		System.out.println(number);
	}
	 
	}
}
