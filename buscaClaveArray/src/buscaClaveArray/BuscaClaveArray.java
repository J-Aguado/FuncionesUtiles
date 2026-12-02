package buscaClaveArray;

public class BuscaClaveArray {
	public static void main(String[] args) {

		int[] numeros = {15, 42, 8, 23, 4, 16};
		System.out.println(buscaClaveArray(numeros,23));
		System.out.println(buscaClaveArray(numeros,99));
		

	}
	static int buscaClaveArray (int a [], int clave) {
		int resultado = 0;
		boolean encontrado = false;
		if (a == null) {
			resultado = -1;
		}
		for (int i = 0; i < a.length && !encontrado; i++) {
			if (a[i] == clave) {
				resultado = i;
				encontrado = true;
			}
		}
		if (!encontrado) {
			resultado = -1;
		}
		return resultado; 
	}
	

}
