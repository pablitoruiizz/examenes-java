package asociacion;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import utiles.Checkers;

public class Revista implements Comparable<Revista> {

	// Propiedades
	private String numero;
	private LocalDate fechaPublicacion;
	private Integer ejemplares;
	private Integer paginasFijas;
	private Integer anuncios;
	private List<Articulo> listaArticulos;
	
	// Constructor
	public Revista(String numero, LocalDate fechaPublicacion, Integer ejemplares, Integer paginasFijas, Integer anuncios, List<Articulo> listaArticulos) {
		this.numero = numero;
		this.fechaPublicacion = fechaPublicacion;
		this.ejemplares = ejemplares;
		this.paginasFijas = paginasFijas;
		this.anuncios = anuncios;
		this.listaArticulos = new ArrayList<>(listaArticulos);
		
		Checkers.check("R2: Debe haber al menos un artículo en la revista.", listaArticulos.size() >= 1);
		Checkers.check("R3: La fecha de publicación de la revista debe ser un lunes.", fechaPublicacion.getDayOfWeek().equals(DayOfWeek.MONDAY));
		Checkers.check("R1: El número total de páginas de la revista debe ser múltiplo de 8.", getNumeroTotalPaginas() % 8 == 0);
	}

	// Getters y Setters
	public LocalDate getFechaPublicacion() {
		return fechaPublicacion;
	}

	public void setFechaPublicacion(LocalDate fechaPublicacion) {
		Checkers.check("R3: La fecha de publicación de la revista debe ser un lunes.", fechaPublicacion.getDayOfWeek().equals(DayOfWeek.MONDAY));
		this.fechaPublicacion = fechaPublicacion;
	}

	public Integer getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(Integer ejemplares) {
		this.ejemplares = ejemplares;
	}

	public String getNumero() {
		return numero;
	}

	public Integer getPaginasFijas() {
		return paginasFijas;
	}

	public Integer getAnuncios() {
		return anuncios;
	}

	public List<Articulo> getListaArticulos() {
		return listaArticulos;
	}
	
	// Propiedades derivadas
	
	public Integer getNumeroTotalPaginas() {
		Integer res = getPaginasFijas();
		for (Articulo cadaArticulo: listaArticulos) {
			res += cadaArticulo.paginas();
		}
		return res;
	}
	
	public Boolean getRevistaTematica() {
		Boolean res = false;
		for (Articulo cadaArticulo: listaArticulos) {
			if (cadaArticulo.articuloLargo()) {
				res = true;
				break;
			}
		}
		return res;
	}
	
	public Extension getExtension() {
		int totalPaginas = getNumeroTotalPaginas();
		Extension res = Extension.BAJA;
		if (totalPaginas >= 32 && totalPaginas <= 64) {
			res = Extension.MEDIA;
		}
		else if (totalPaginas > 64) {
			res = Extension.ALTA;
		}
		return res;
	}

	// Representación como cadena - toString
	@Override
	public String toString() {
		return "Revista [numero=" + numero + ", fechaPublicacion=" + fechaPublicacion + ", ejemplares=" + ejemplares
				+ ", paginasFijas=" + paginasFijas + ", anuncios=" + anuncios + ", listaArticulos=" + listaArticulos
				+ "]";
	}

	// Criterio de igualdad - numero
	@Override
	public int hashCode() {
		return Objects.hash(numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Revista other = (Revista) obj;
		return Objects.equals(numero, other.numero);
	}

	// Criterio de ordenación - numero
	@Override
	public int compareTo(Revista o) {
		return getNumero().compareTo(o.getNumero());
	}
}