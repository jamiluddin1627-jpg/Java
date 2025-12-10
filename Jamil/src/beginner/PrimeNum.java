package beginner;

import java.util.*;

public class PrimeNum {
	int number;
	public PrimeNum(int numb) {
		number = numb;
	}
	public void prime() {
		 int i,count=0;
		//for(j=)
		    for(i=2;i<number;i++) {
		    	if(number%i==0) {
		    		count++;
		    	}
		    }
		     if(count==0) {
		   System.out.println("Prime number");
		     }
		     else {
		    	 System.out.println("Not Prime");
		 
		   
		     }
		 }

	public static void main(String[] args) {
     try (Scanner sc = new Scanner(System.in)) {
		System.out.print("Enter the range: ");
		 int no = sc.nextInt();
		 PrimeNum obj = new PrimeNum(no);
		 obj.prime();
	}
    }
}
