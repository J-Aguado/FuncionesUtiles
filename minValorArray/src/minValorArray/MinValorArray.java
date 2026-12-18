package minValorArray;

public class MinValorArray {
	public static void main(String[] args) {
		
	}
	//Array que recibe un array a[] y devuelve un array resultado [minValor, indiceMinValor]
	static int[] minimoValorArray (int a[]) {
		int minimoValor = 0;
		int indiceMinValor = Integer.MAX_VALUE;
		
		for (int i = 0; i < a.length; i++) {
			if (a[i] < minimoValor) {
				minimoValor= a[i];
				indiceMinValor=i;
			}
		}
		int [] arrayResultados = {minimoValor,indiceMinValor};
		return arrayResultados;
	}

}
