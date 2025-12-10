package Array_Type;

public class TwoDaArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int twoD[][]=new int[4][5];
		int x, y, k =0;
		for(x=0;x<4;x++) {
			for(y=0;y<5;y++) {
				twoD[x][y]=k;
				k++;
			}
		}
		for(x=0;x<4;x++) {
			for(y=0;y<5;y++) {
				System.out.print(twoD[x][y]+" \f ");
			}
			System.out.println();
		}

	}

}
