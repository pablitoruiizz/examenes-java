package asociacion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import utiles.Checkers;

public class Asociacion {

	// Propiedades
	private String nombre;
	private Integer año;
	private List<Revista> listaRevistas;
	
	// Constructor
	public Asociacion(String nombre, Integer año, List<Revista> listaRevistas) {
		this.nombre = nombre;
		this.año = año;
		this.listaRevistas = new ArrayList<>(listaRevistas);
	}

	// Getters y Setters
	public String getNombre() {
		return nombre;
	}

	public Integer getAño() {
		return año;
	}

	public List<Revista> getListaRevistas() {
		return listaRevistas;
	}

	// Representación como cadena
	@Override
	public String toString() {
		return "Asociacion [nombre=" + nombre + ", año=" + año + ", listaRevistas=" + listaRevistas.size() + "]";
	}

	// Criterio de igualdad - nombre, año
	@Override
	public int hashCode() {
		return Objects.hash(año, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Asociacion other = (Asociacion) obj;
		return Objects.equals(año, other.año) && Objects.equals(nombre, other.nombre);
	}
	
	// Otras operaciones
	
	public Integer getNumeroRevistas() {
		return getListaRevistas().size();
	}
	
	public void incorporaRevista(Revista revistaMeDan) {
		if (!listaRevistas.contains(revistaMeDan)) {
			listaRevistas.add(revistaMeDan);
		}
	}
	
	public LocalDate obtieneFechaRevista(Integer posicionLista) {
		Checkers.check("La posición debe ser >= 0 y < " + listaRevistas.size(), posicionLista >= 0 && posicionLista < listaRevistas.size());
		return listaRevistas.get(posicionLista).getFechaPublicacion();
	}
}
