package mid;
import java.util.*;
public class ShowRoom {
	String name;
	long mobno;
	double cost;
	double dis;
	double amount;
	
	public ShowRoom() {
		name = " ";
		mobno = 0 ;
		cost = 00.00;
		dis = 0.0;
		amount = 0.0;
	}
   void input() {
	   Scanner sc = new Scanner(System.in);
	   System.out.println("Name :");
	   name = sc.nextLine();
	   System.out.println("Mobile No :");
	   mobno = sc.nextInt();
	   System.out.println("Cost :");
	   cost = sc.nextDouble();
	   
   }
   void calculate() {
	   if(cost<=10000) {
		   dis = cost*0.05;
	   }
	   else if(cost>10000 && cost<=20000) {
		   dis = cost*0.1;
	   }
	   else if(cost>20000 && cost<=35000) {
		   dis = cost*0.15;
	   }
	   else {
		   dis = cost*0.2;
	   }
	   amount = cost - dis;
	    
   }
   public void display() {
	   System.out.println("Customer name: "+name);
	   System.out.println("Mobile No :"+mobno);
	   System.out.println("Amount after paid: "+amount);
   }
   public static void main(String args[]) {
	   ShowRoom s = new ShowRoom();
	   s.input();
	   s.calculate();
	   s.display();
	   }
}
