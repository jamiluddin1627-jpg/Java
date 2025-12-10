package question;

import java.util.TreeSet;
import java.util.Iterator;

public class TotalExpense {
    public static void main(String[] args) {
        double[] expenses = {25.5, 100.0, 97.25, 114.5, 200.0};
        TreeSet<Double> set = new TreeSet<Double>();
        for (double expense : expenses) {
             set.add(expense);
        }
        Iterator<Double>  iterator =  set.iterator();
        double totalExpense = 0;
        while (iterator.hasNext()) {
            totalExpense += iterator.next();
        }
        System.out.println("Total Expense: " + totalExpense);
    }
}