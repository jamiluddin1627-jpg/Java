package operators;

import java.util.Scanner;
import java.util.StringTokenizer;

public class CodeMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc = new Scanner(System.in);
      String[] mat = {"","","","",""};
      int i = 0;
      while(sc.hasNextLine()) {
    	  if(i>4)break;
    	  String st = sc.nextLine();
    	  mat[i] = mat[i].concat(st);
    	  i++;
    	  
      }
      int[][] m = new int [5][5];
      int j = 0, k = 0;
      boolean br = false;
      for (String str : mat) {
    	  StringTokenizer tokenizer = new StringTokenizer(str," ");
    	  while(tokenizer.hasMoreTokens()) {
    		  if(j<=4&&k<=4) {
    			  String s = tokenizer.nextToken();
    			  m[j][k]=Integer.valueOf(s);
    			  if(m[j][k] == 1)br=true;
    			  if(br)break;
    			  k++;
    		  }
    	  }
    	if(br)break;
    	k=0;
    	j++;
    	
      }
      sc.close();
      int result = Math.abs(j-2)+Math.abs(k-2);
      System.out.println(result);
	}

}
