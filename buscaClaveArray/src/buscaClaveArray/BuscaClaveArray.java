package buscaClaveArray;

public class BuscaClaveArray {
	public static void main(String[] args) {
		int array[] = new int {1,2,3,4,5,6,7,8};
		buscaClaveArray(array, 0);
		//Cambios en busca
	}
	static int buscaClaveArray (int a [], int clave) {
		int indiceClave = 0;
		int indiceBusqueda = 0;
		
		while (indiceBusqueda < a.length && a[indiceBusqueda] != clave) {
			indiceBusqueda++;
			}
			if (indiceBusqueda < a.length) {
				// claveBusqueda se encuentra dentro dentro del array
				
			} else {
				// el indice se saldra de rango o no se encuentra claveBusqueda en el array
				indiceBusqueda = -1;
			}
		return indiceClave;
	}
	

}
