package Ordenamientoo;


public class OrdenadorDemo {

	public static void main(String[] args) {
		
		Ordenable[] mix = new Ordenable[3];
		
		mix[0] = new Pelicula ("El grito", 2002, "Terror");
		mix[1] = new Libro ("Death Note", 2003, "Terror", "12345", "Tsugumi Ohba");
		mix[2] = new Remera ("Vans T-shirt","S", 2005);
		
		
		Ordenable[] mix2 = new Ordenable[6];
		
		mix2[0] = new Pelicula ("El jinete sin cabeza", 2004, "Terror");
		mix2[1] = new Pelicula ("El extraño mundo de jack ", 2002, "Horror/Musical");
		mix2[2] = new Pelicula ("Scooby Doo", 2002, "Comedia");
		mix2[3] = new Pelicula ("Avengers", 2012, "Accion");
		mix2[4] = new Libro ("Naruto", 2000, "Shonen", "432432", "Masashi Kishimoto");
		mix2[5] = new Libro ("Dragon ball Z", 1998, "Shonen", "43254312", "Akira Toriyama");
		//Antes de ordenar
		System.out.println("Antes de ordenar:");
		for (Ordenable item : mix) {
			System.out.println(item);
		}
		
		//Ordenadas por año
		Ordenador.ordenar(mix, "nombre");
		
		System.out.println("\n Ordenadas por nombre: ");
		for (Ordenable item : mix) {
			System.out.println(item);
			
		}
		
		
		//Ordenadas por nombre
		
		Ordenador.ordenar(mix, "anio");
		
		System.out.println("\n Ordenadas por año: ");
		for (Ordenable item : mix) {
			System.out.println(item);
		}
		
		
		Ordenador.ordenar(mix2, "anio");
		
		System.out.println("\n Ordenadas por año: ");
		
		for (Ordenable item : mix2) {
			System.out.println(item);
		}
		
	}
	
}