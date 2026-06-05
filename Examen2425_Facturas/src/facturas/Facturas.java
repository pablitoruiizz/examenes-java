package facturas;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Facturas {
	
	// Propiedades
	private List<Factura> listaFacturas;
	
	// Constructor
	public Facturas(Stream<Factura> listaFacturas) {
		this.listaFacturas = listaFacturas.collect(Collectors.toList());
	}

	// Getters y Setters
	public List<Factura> getListaFacturas() {
		return listaFacturas;
	}
	
	// Representación como cadena - toString
	@Override
	public String toString() {
		return "Facturas [listaFacturas=" + listaFacturas + "]";
	}

	// Criterio de igualdad - listaFacturas
	@Override
	public int hashCode() {
		return Objects.hash(listaFacturas);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Facturas other = (Facturas) obj;
		return Objects.equals(listaFacturas, other.listaFacturas);
	}	
}
