package operators;

import java.util.Arrays;

import java.util.Scanner;

import java.util.TreeSet;

public class IWannaBeTheGuy {
	
	public int[] mergeArray(int[] x, int[] y) {
		int len = x.length+y.length;
		int[] r =  new int[len];
		int k = 0;
		for(int i=0;i<len;i++) {
			if(i<x.length) {
				r[k] = x[i];
			}
			else 
			{
				r[k] = y[i-x.length];
			}
			k++;	
		}
			Arrays.sort(r);
			return r;
	}
	public int findmax(int[]r) {
		int max = 0;
		for (int i=0; i<r.length;i++) {
			if(r[i]>max) {
				max = r[i];
			}
		}
		return max;
	}
	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String[] st = new String[4];
      int idx=0;
      while(sc.hasNext()) {
    	  st[idx++] = sc.next();
    	  if(idx>2) {
    		  sc.close();
    		  break;
    	  }
      }
      int level = Integer.valueOf(st[0]);
      int nolv1 = 0;
      int cnt =0 ;
      int x[] = new int [st[1].length()-1];
      int y[] = new int [st[2].length()-1];
      for( int j=1; j<st.length-1; j++) {
    	String[] sk = st[j].split(" ");
    	nolv1 = Integer.valueOf(sk[0]);
    	if(cnt==0) {
    		for(int i=0;i<nolv1;i++) {
    			x[i]=Integer.valueOf(sk[i+1]);
    		}
    	}
    	else {
    		for(int i=0;i<nolv1;i++) {
    			y[i]=Integer.valueOf(sk[i+1]);
    		}
    	}
    	cnt++;
      }
      IWannaBeTheGuy o = new IWannaBeTheGuy();
      int[] r = o.mergeArray(x, y);
      TreeSet<Integer> s = new TreeSet<Integer>();
      for(int t: r) {
    	  s.add(t);
      }
    	if(s.size()-1==level && level==o.findmax(r)) {	  
    		System.out.println("I become the guy");
    	}
    	else {
    		System.out.println("Oh, my keyboard");
    	}
	}
}
