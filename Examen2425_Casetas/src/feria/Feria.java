package feria;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Feria {

	// Propiedades
	private Integer año;
	private Set<CasetaFeria> conjuntoCasetas;
	
	// Constructor
	public Feria(Set<CasetaFeria> conjuntoCasetas) {
		this.conjuntoCasetas = new HashSet<>(conjuntoCasetas);
		this.año = LocalDate.now().getYear();
	}

	// Getters y Setters
	
	public Integer getAño() {
		return año;
	}

	public Set<CasetaFeria> getConjuntoCasetas() {
		return conjuntoCasetas;
	}
	
	// Representación como cadena - toString
	@Override
	public String toString() {
		return "Feria [año=" + año + ", conjuntoCasetas=" + conjuntoCasetas.size() + "]";
	}

	// Criterio de igualdad - año, conjuntoCasetas
	@Override
	public int hashCode() {
		return Objects.hash(año, conjuntoCasetas);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Feria other = (Feria) obj;
		return Objects.equals(año, other.año) && Objects.equals(conjuntoCasetas, other.conjuntoCasetas);
	}

	// Otras operaciones
	
	public Integer getNumeroCasetas() {
		return conjuntoCasetas.size();
	}
	
	public void incorporaCaseta(CasetaFeria casetaMeDan) {
		conjuntoCasetas.add(casetaMeDan);
	}
	
	public void eliminaCaseta(CasetaFeria casetaMeDan) {
		conjuntoCasetas.remove(casetaMeDan);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

