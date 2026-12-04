package mediaFilasArrayBidimensional;

public class MediaFilasArrayBidimensional {
	public static void main(String[] args) {
		
	}
	static double mediaFilas (int[][] array, int filaSeleccionada, int columnas) {		//Media fila seleccionada
		filaSeleccionada-=1;
		double mediaFilas = 0;
		for (int i=0; i<columnas; i++) {
			mediaFilas += array[filaSeleccionada][i];
		}
		mediaFilas = (double) mediaFilas / columnas;
		return mediaFilas;
		
	}

}
