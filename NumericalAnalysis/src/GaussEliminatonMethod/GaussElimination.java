package GaussEliminatonMethod;

import java.util.Scanner;

public class GaussElimination {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i, j, k, n;
		float ratio;
		System.out.println("Enter the value of unknowns: ");
		n = sc.nextInt();
		System.out.println("Enter the value of Matrix: ");
		float mat[][] = new float[n][n + 1];
		
		for (i = 0; i < n; i++) {
			for (j = 0; j < n + 1; j++) {
				mat[i][j] = sc.nextFloat();
			}
		}
		float gaussMat[][] = new float[n][n + 1];
		for (i = 0; i < n; i++) {
			for (j = 0; j < n + 1; j++) {
				gaussMat[i][j] = mat[i][j];
			}
		}
		for (i = 0; i < n; i++) {
			for (j = 0; j < n; j++) {
				if (j > i) {
					ratio = gaussMat[j][i] / gaussMat[i][i];
					for (k = 0; k < n + 1; k++) {
						gaussMat[j][k] = gaussMat[j][k] - (ratio * gaussMat[i][k]);
					}
				}
			} 
		}
		System.out.println("The Echelon form of the input matrix is: ");
		for (i = 0; i < n; i++) {
			for (j = 0; j < n + 1; j++) {
				System.out.print(gaussMat[i][j] + " ");
			}
			System.out.println();
		}
		
		 	}
}