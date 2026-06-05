package feria;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import utiles.Checkers;

public class CasetaFeria implements Comparable<CasetaFeria> {
	
	// Propiedades
	private String nombre;
	private TipoCaseta tipoCaseta;
	private Integer modulo;
	private Integer aforo;
	private Set<Producto> menu;
	private String musica;
	private Boolean accesoAdaptado;
	private Double valoracion;
	
	// Constructor
	public CasetaFeria(String nombre, TipoCaseta tipoCaseta, Integer modulo, Integer aforo, Set<Producto> menu, String musica, Boolean accesoAdaptado, Double valoracion) {
		this.nombre = nombre;
		this.tipoCaseta = tipoCaseta;
		this.modulo = modulo;
		this.aforo = aforo;
		this.menu = new HashSet<>(menu);
		this.musica = musica;
		this.accesoAdaptado = accesoAdaptado;
		this.valoracion = valoracion;
		
		Checkers.check("R1: La valoración debe estar comprendida entre 0 y 100", valoracion >= 0 && valoracion <= 100);
		Checkers.check("R2: Debe haber al menos un elemento dentro del menú", menu.size() >= 1);
	}

	// Getters y Setters
	public String getMusica() {
		return musica;
	}

	public void setMusica(String musica) {
		this.musica = musica;
	}

	public Double getValoracion() {
		return valoracion;
	}

	public void setValoracion(Double valoracion) {
		Checkers.check("R1: La valoración debe estar comprendida entre 0 y 100", valoracion >= 0 && valoracion <= 100);
		this.valoracion = valoracion;
	}

	public String getNombre() {
		return nombre;
	}

	public TipoCaseta getTipoCaseta() {
		return tipoCaseta;
	}

	public Integer getModulo() {
		return modulo;
	}

	public Integer getAforo() {
		return aforo;
	}

	public Set<Producto> getMenu() {
		return menu;
	}

	public Boolean getAccesoAdaptado() {
		return accesoAdaptado;
	}

	// Propiedades derivadas
	
	public Double getPrecioMedio() {
		return getMenu().stream()
				.mapToDouble(Producto::precio)
				.average()
				.getAsDouble();
	}
	
	public Boolean getCasetaBarata() {
		return getMenu().stream()
				.allMatch(f -> f.precio() < 10.0);
	}
	
	// Representación como cadena - toString
	@Override
	public String toString() {
		return "CasetaFeria [nombre=" + nombre + ", tipoCaseta=" + tipoCaseta + ", modulo=" + modulo + ", aforo="
				+ aforo + ", menu=" + menu.size() + ", musica=" + musica + ", accesoAdaptado=" + accesoAdaptado
				+ ", valoracion=" + valoracion + "]";
	}
	
	// Criterio de igualdad - nombre, modulo
	@Override
	public int hashCode() {
		return Objects.hash(modulo, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CasetaFeria other = (CasetaFeria) obj;
		return Objects.equals(modulo, other.modulo) && Objects.equals(nombre, other.nombre);
	}

	// Criterio de ordenación - modulo, nombre
	@Override
	public int compareTo(CasetaFeria o) {
		int res = getModulo().compareTo(o.getModulo());
		if (res == 0) {
			res = getNombre().compareTo(o.getNombre());
		}
		return res;
	}
}