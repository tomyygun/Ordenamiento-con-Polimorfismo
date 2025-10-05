package Ordenamientoo;

public class Pelicula implements Ordenable{
	
	private String nombre;
	private String genero;
	private int anio;
	
	public Pelicula(String nombre, int anio, String genero) {
		this.nombre = nombre;
		this.anio = anio;
		this.genero = genero;
	}
	
	@Override
	public String getNombre() {
		return nombre;
	}
	
	public String getGenero() {
		return genero;
	}
	
	@Override
	public int getAnio() {
		return anio;
	}
	
	@Override
	public int CompararCon(Ordenable otro, String criterio) {
		if (criterio.equals("anio")) {
			return this.anio - otro.getAnio();
		} else if (criterio.equals("nombre")) {
			return this.nombre.compareTo(otro.getNombre());
			}
			
			return 0;
		}
	
	
	@Override
	public String toString() {
		return "Pelicula: " + nombre + " (" + anio +")";
	}
	



	
}
