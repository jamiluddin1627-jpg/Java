package operators;
import java.util.Scanner;

public class OpEquals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		String name=null;
		int num=0;
		int i=0;
		int[] numbers = new int[10];
		double[] no = new double[10];
		/*while(input.hasNextLine()) {
			if(input.hasNextInt()) {
				Numb = input.nextInt();				
				System.out.println("Value of b : "+numb);
			}
			else if(input.hasNext()) {
				name = input.next();
				System.out.println("Value of a : "+name);
			    try{
			    	if(name.equals("q!")) {
			    		input.close();
			    		break;
			    	}			    	
			    }
			    catch(Exception e) {
			    	System.out.println("INPUT FINISHED!");
			    }
			}
		}*/
		
		while(input.hasNext()) {
			if((i<10)&&(input.hasNextDouble()))
				no[i++]=input.nextDouble();
			else {
				input.close();
	    		break;
			}		
		}
		for(int n: numbers) {
			System.out.println(n);
		}
		for(double n: no) {
			System.out.println(n);
		}
	}
}