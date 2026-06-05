package facturas;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

import utiles.Checkers;

public class Factura implements Comparable<Factura> {
	
	// Propiedades
	private String numero;
	private LocalDate fecha;
	private String cliente;
	private String pais;
	private Double impuestos;
	private TipoCliente tipoCliente;
	private List<Producto> listaProductos;
	
	// Constructor
	public Factura(String numero, LocalDate fecha, String cliente, String pais, Double impuestos, TipoCliente tipoCliente, List<Producto> listaProductos) {
		this.numero = numero;
		this.fecha = fecha;
		this.cliente = cliente;
		this.pais = pais;
		this.impuestos = impuestos;
		this.tipoCliente = tipoCliente;
		this.listaProductos = listaProductos;
		
		Checkers.check("R1: El porcentaje de impuestos no puede ser negativo ni superior a 100", impuestos >= 0.0 && impuestos <= 100);
		Checkers.check("R2: La lista de productos no puede estar vacía", !listaProductos.isEmpty());
	}

	// Getters y Setters
	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public Double getImpuestos() {
		return impuestos;
	}

	public void setImpuestos(Double impuestos) {
		Checkers.check("R1: El porcentaje de impuestos no puede ser negativo ni superior a 100", impuestos >= 0.0 && impuestos <= 100);
		this.impuestos = impuestos;
	}

	public TipoCliente getTipoCliente() {
		return tipoCliente;
	}

	public void setTipoCliente(TipoCliente tipoCliente) {
		this.tipoCliente = tipoCliente;
	}

	public String getNumero() {
		return numero;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public List<Producto> getListaProductos() {
		return listaProductos;
	}
	
	// Propiedades derivadas
	
	public Double getPrecioTotal() {
		Double precio = listaProductos.stream()
				.mapToDouble(Producto::precio)
				.sum();
		return precio * (1.0 + (getImpuestos() / 100.0));
	}

	public Integer getNumeroProductos() {
		return listaProductos.size();
	}
	
	public Integer getNumeroCategoriasDistintas() {
		Long res = listaProductos.stream()
				.map(Producto::categoria)
				.distinct()
				.count();
		return res.intValue();
	}

	// Representación como cadena
	@Override
	public String toString() {
		return "Factura [numero=" + numero + ", fecha=" + fecha + ", cliente=" + cliente + ", pais=" + pais
				+ ", impuestos=" + impuestos + ", tipoCliente=" + tipoCliente + ", listaProductos=" + listaProductos
				+ "]";
	}

	// Criterio de igualdad - numero, fecha
	@Override
	public int hashCode() {
		return Objects.hash(fecha, numero);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Factura other = (Factura) obj;
		return Objects.equals(fecha, other.fecha) && Objects.equals(numero, other.numero);
	}

	// Criterio de ordenación - fecha, numero
	@Override
	public int compareTo(Factura o) {
		int res = getFecha().compareTo(o.getFecha());
		if (res == 0) {
			res = getNumero().compareTo(o.getNumero());
		}
		return res;
	}
}