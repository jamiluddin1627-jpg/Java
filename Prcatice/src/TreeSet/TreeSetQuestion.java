package TreeSet;
import java.util.*;

public class TreeSetQuestion {

	public static void main(String[] args) {
		 double[] expense = {25.5, 100.0, 97.25, 114.5, 200.0};
		 TreeSet<Double> set = new TreeSet<Double>();
		 for (double d: expense) {
			 set.add(d);
		 }
		 Iterator<Double> it = set.iterator();
		 double totalExpense = 0;
		 while(it.hasNext()) {
			 totalExpense+=it.next();
		 }
		 System.out.println(totalExpense);
	}

}
