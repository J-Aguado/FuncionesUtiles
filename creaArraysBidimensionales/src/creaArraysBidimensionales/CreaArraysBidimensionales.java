package creaArraysBidimensionales;

import java.util.Arrays;
import java.util.Scanner;

public class CreaArraysBidimensionales {
	public static void main(String[] args) {
		
	}
	static int[][] creaArrayBidimensional(Scanner sc, int filas, int columnas) {
		int [][]arrayBidimensional = new int [filas][columnas];
		for (int i=0; i<filas; i++) {
			for (int j=0; j<columnas; j++) {
				System.out.print("Introduce la nota del alumno [" + (i+1) + "] " + " Su nota del " +(j+1)+ " trimestre: ");
				arrayBidimensional [i][j] = sc.nextInt();
			}
		}
		System.out.println(Arrays.deepToString(arrayBidimensional));
		return arrayBidimensional;
	}
	

}
