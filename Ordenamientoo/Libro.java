package Ordenamientoo;

public class Libro implements Ordenable{

	private String nombre;
	private String genero;
	private String isbn;
	private String autor;
	private int anio;
	
	
	public Libro(String nombre, int anio,String genero, String isbn, String autor) {
		this.nombre = nombre;
		this.anio = anio;
		this.genero = genero;
		this.isbn= isbn;
		this.autor = autor;
	}

	@Override
	public String getNombre() {
		return nombre;
	}


	public String getGenero() {
		return genero;
	}

	public String getIsbn() {
		return isbn;
	}

	public String getAutor() {
		return autor;
	}

	@Override
	public int getAnio() {
		return anio;
	}

	@Override
	public int CompararCon(Ordenable otro, String criterio) {
		if (criterio.equals("anio")) {
			return this.anio - otro.getAnio();
		} else if (criterio.equals("nombre")){
			return this.nombre.compareTo(otro.getNombre());
		}
		return 0;
	}
	
	@Override
	public String toString() {
		return "Libro: " + nombre + "(" + anio + ")";
	}
		
	
	
}
