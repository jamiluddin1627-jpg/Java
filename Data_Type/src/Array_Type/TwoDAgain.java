package Array_Type;

public class TwoDAgain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int twoD[][]=new int[4][];
		twoD[0] = new int[1];
		twoD[1] = new int[2];
		twoD[2] = new int[3];
		twoD[3] = new int[4];
		int x, y, k =0;
		for(x=0;x<4;x++) {
			for(y=0;y<x+1;y++) {
				twoD[x][y]=k;
				k++;
			}
		}
		for(x=0;x<4;x++) {
			for(y=0;y<x+1;y++) {
				System.out.print(twoD[x][y]+" ");
			}
			System.out.println();
		}

	}

}

