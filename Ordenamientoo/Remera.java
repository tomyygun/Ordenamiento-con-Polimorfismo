package Ordenamientoo;

public class Remera implements Ordenable{
	private String nombre;
	private String talle;
	private int anio;
	
	public Remera(String nombre, String talle, int anio) {
		this.nombre = nombre;
		this.talle = talle;
		this.anio = anio;
	}
	
	@Override
	public String getNombre() {
		return nombre;
	}
	
	public String getTalle() {
		return talle;
	}
	
	@Override
	public int getAnio() {
		return anio;
	}

	@Override
	public int CompararCon(Ordenable otro, String criterio) {
		
		if (criterio.equals("anio")) {
			return this.anio - otro.getAnio();
		} else if(criterio.equals("nombre")) {
			return this.nombre.compareTo(otro.getNombre());
		}
		return 0;
	}
	
	@Override
    public String toString() {
        return "Remera: " + nombre + " (" + anio + ")";
    }
	
	
	
	
}
