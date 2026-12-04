package mediaArrayBidimensional;

public class MediaArrayBidimensional {
	public static void main(String[] args) {
		
	}
	static double mediaArrayBidimensional (int [][]array, int filas, int columnas) {
		int sumatorio =0;
		double media = 0;
		for (int i=0; i<filas; i++) {
			for (int j=0; j<columnas; j++) {
				sumatorio+=array[i][j];
			}
		}
		media = (double) sumatorio / (filas*columnas);
		return media;
		
	}
	

}
