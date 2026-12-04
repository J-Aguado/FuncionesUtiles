package mediaColumnaArrayBidimensional;

public class MediaColumnaArrayBidimensional {
	public static void main(String[] args) {
		
	}
	static double mediaColumnas (int[][] array, int filas, int columnaSeleccionada) { //Media columna seleccionada
		columnaSeleccionada-=1;
		double mediaColumna = 0;
		for (int i=0; i<filas; i++) {
			mediaColumna += array[i][columnaSeleccionada];
		}
		mediaColumna = (double) mediaColumna / filas;
		return mediaColumna;
		
	}

}
