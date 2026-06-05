package facturas;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EstadisticasFacturas extends Facturas {

	// No añado propiedades nuevas porque no hay
	// Constructor
	public EstadisticasFacturas(Stream<Factura> listaFacturas) {
		super(listaFacturas);
	}

	// Representación como cadena - toString, igual pero añadiendo número de facturas
	@Override
	public String toString() {
		return super.toString() + "Número de facturas: " + getListaFacturas().size();
	}

	// TRATAMIENTOS SECUENCIALES
	
	// 1. getPrecioTotalNFacturasMasRecientesCliente: Dado un nombre de un cliente y un número entero n, devuelve la lista con los precios totales de las n facturas más recientes 
	// de ese cliente. (1 pto)
	
	public List<Double> getPrecioTotalNFacturasMasRecientesCliente(String nombreClienteMeDan, Integer n) {
		return getListaFacturas().stream()
				.filter(c -> c.getCliente().trim().equalsIgnoreCase(nombreClienteMeDan.trim()))
				.sorted(Comparator.comparing(Factura::getFecha).reversed())
				.limit(n)
				.map(Factura::getPrecioTotal)
				.collect(Collectors.toList());
	}
	
	// 2. getProductoMasCaroPosteriorFecha: Dada una fecha, devuelve el producto de mayor precio de las facturas que se hayan realizado con posterioridad a esa fecha. 
	// Si no se puede calcular, eleva NoSuchElementException. (1 pto)
	
	public Producto getProductoMasCaroPosteriorFecha(LocalDate fechaMeDan) {
		return getListaFacturas().stream()
				.filter(d -> d.getFecha().isAfter(fechaMeDan))
				.flatMap(f -> f.getListaProductos().stream())
				.max(Comparator.comparing(Producto::precio))
				.orElseThrow(() -> new NoSuchElementException("No se encontraron productos."));
	}
	
	// 3. getNumeroDeCategoriasDistintasPorCliente: Devuelve un SortedMap en el que se asocia a cada cliente con el número de categorías distintas de productos compradas por ese cliente.
	// Implemente este método con bucles. (1,5 ptos)
	
	public SortedMap<String, Integer> getNumeroDeCategoriasDistintasPorCliente() {
		
		 SortedMap<String, Integer> res = new TreeMap<>();
		 
		 // String cliente: conjuntoCategorias
		 Map<String, Set<String>> mapa = new HashMap<>();
		
		 for (Factura cadaFactura: getListaFacturas()) {
			 String clave = cadaFactura.getCliente();
			 if (!mapa.containsKey(clave)) {
				 mapa.put(clave, new HashSet<>());
			 }
			 for (Producto cadaProducto: cadaFactura.getListaProductos()) {
				 String valor = cadaProducto.categoria();
				 mapa.get(clave).add(valor);
			 }
		 }
		 
		 for (Map.Entry<String, Set<String>> par: mapa.entrySet()) {
			 res.put(par.getKey(), par.getValue().size());
		 }
		 return res;
	}
	
	// 4. getPorcentajeFacturasDePaisPorTipoCliente: Dado un país, devuelve un SortedMap ordenado alfabéticamente que indique, para cada tipo de cliente (REGULAR, PREMIUM, VIP), 
	// qué porcentaje representan sus facturas respecto al total de facturas emitidas en ese país.(1,5 ptos)
	
	public SortedMap<TipoCliente, Double> getPorcentajeFacturasDePaisPorTipoCliente(String paisMeDan) {
		Long numeroFacturasPais = getListaFacturas().stream()
				.filter(v -> v.getPais().equals(paisMeDan))
				.count();
		
		if (numeroFacturasPais == 0) {
			return new TreeMap<>();
		}
		
		return getListaFacturas().stream()
				.filter(v -> v.getPais().equals(paisMeDan))
				.collect(Collectors.groupingBy(
						Factura::getTipoCliente,
						TreeMap::new, 
						Collectors.collectingAndThen(
								Collectors.counting(), 
								numeroFacturaTipo -> 100.0 * numeroFacturaTipo/numeroFacturasPais)));
	}
	
	// 5. getGastoTotalSuperiorUmbralPorClienteConCategoria: Dada una categoría y un umbral numérico, devuelve un Map en el que a cada cliente le hace corresponder su gasto total 
	// acumulado, contando solo aquellas facturas que incluyen al menos un producto de esa categoría. El Map resultado solo debe incluir aquellos clientes cuyo gasto total acumulado
	// supere el umbral. (1,5 ptos)
	
	public Map<String, Double> getGastoTotalSuperiorUmbralPorClienteConCategoria(String categoriaMeDan, Integer umbral) {
		return getListaFacturas().stream()
				.filter(d -> d.getListaProductos().stream()
						.anyMatch(p -> p.categoria().equalsIgnoreCase(categoriaMeDan)))
				.collect(Collectors.groupingBy(
						Factura::getCliente,
						Collectors.summingDouble(Factura::getPrecioTotal)))
				.entrySet().stream()
				.filter(entry -> entry.getValue() > umbral)
				.collect(Collectors.toMap(
						Map.Entry::getKey,
						Map.Entry::getValue));
	}
}
