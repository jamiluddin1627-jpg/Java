package operators;
import java.util.*;
public class BeautifulMatrix {

	public static void main( String[] args) {
	
       Scanner sc = new Scanner(System.in);
       int matrix[][] = new int [5][5];
       int i, j, target=0;
       for (i=0;i<5;i++) {
    	   for(j=0;j<5;j++) {
    		   matrix[i][j]=sc.nextInt();
    		   if(matrix[i][j]==1) {
    			   target+= Math.abs(i-2)+Math.abs(j-2);
    			   break;
    		   }
    		   
    	   }
       }
       /*for (i=0;i<5;i++) {
    	   for(j=0;j<5;j++) {
    		System.out.print(matrix[i][j]+" ");
    	   }
    	   System.out.println(" ");
       }*/
  
       System.out.println(target);
	}
}
 
