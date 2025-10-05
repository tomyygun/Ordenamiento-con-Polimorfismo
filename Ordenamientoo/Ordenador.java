package Ordenamientoo;
import java.util.Arrays;
import java.util.Comparator;

public class Ordenador {
	public static void ordenar(Ordenable[] arreglo, String criterio) {
		
		Comparator<Ordenable> comparador = new Comparator<Ordenable>() {
			@Override
			public int compare(Ordenable o1, Ordenable o2) {
				return o1.CompararCon(o2, criterio);
			}
		};
		
		Arrays.sort(arreglo, comparador);
		
	}
}
