package creaArraysBidimensionalesAleatorias;

public class CreaArraysBidimensionalesAleatorias {
	public static void main(String[] args) {
		
	}
	static int [][] generaArrayBidimensionalAleatoria (int filas, int columnas){		//Genera array aleatoria con numeros del 0 al 10
		int [][]arrayBidimensionalAleatoria = new int [filas][columnas];
		for (int i=0; i<filas; i++) {
			for (int j=0; j<columnas; j++) {
				arrayBidimensionalAleatoria [i][j] = generaNummeroAleatorio(0, 10);
			}
		}
		return arrayBidimensionalAleatoria;
	}
	static int generaNummeroAleatorio (int MIN, int MAX) {
		int numero = (int)(Math.random()*(MAX - MIN + 1)) + MIN;
		return numero;
	}
	

}
