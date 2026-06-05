package feria;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FeriaGestion extends Feria {

	// Constructor
	public FeriaGestion(Set<CasetaFeria> conjuntoCasetas) {
		super(conjuntoCasetas);
	}

	// Representación como cadena - toString - Igual que clase padre añadiendo todas las casetas separadas por un salto de línea
	@Override
	public String toString() {
		String s = getConjuntoCasetas().stream()
				.map(Object::toString)
				.collect(Collectors.joining("\n"));
		return super.toString() + "\n" + s;
	}
	
	// TRATAMIENTOS SECUENCIALES
	
	// EJERCICIO 1
	// getPrecioMaxProducto: Dado un tipo de caseta (pública o privada), devuelve un Map donde las claves son los nombres de los productos ofertados en casetas de ese tipo, 
	// y los valores el precio máximo registrado para ese producto en todas las casetas. Implemente este método con bucles. (1,5 ptos)
	
	public Map<String, Double> getPrecioMaxProducto(TipoCaseta tipoCasetaMeDan) {
		
		Map<String, Double> res = new HashMap<>();
		
		for (CasetaFeria cadaCaseta: getConjuntoCasetas()) {
			
			if (cadaCaseta.getTipoCaseta().toString().trim().equalsIgnoreCase(tipoCasetaMeDan.toString().trim())) {
				
				for (Producto cadaProducto: cadaCaseta.getMenu()) {
					String clave = cadaProducto.nombre();
					Double valor = cadaProducto.precio();
					
					if (!res.containsKey(clave) || res.get(clave) < valor) {
						res.put(clave, valor);
					}
				}
			}
		}
		return res;
	}
	
	// EJERCICIO 2
	// getValoracionMediaTipoCasetaAccesible: Dado un tipo de caseta (pública o privada) y un booleano que representa un valor de accesibilidad, devuelve la valoración media 
	// de todas las casetas de ese tipo que tengan el acceso adaptado según el valor indicado. Si no hay casetas que cumplan ambas condiciones, el método debe devolver 0.0. (1 pto)
	
	public Double getValoracionMediaTipoCasetaAccesible(TipoCaseta tipoCasetaMeDan, Boolean valorAccesoMeDan) {
		return getConjuntoCasetas().stream()
				.filter(g -> g.getTipoCaseta().equals(tipoCasetaMeDan) && g.getAccesoAdaptado().equals(valorAccesoMeDan))
				.mapToDouble(d -> d.getValoracion())
				.average()
				.orElse(0.0);
	}
	
	// EJERCICIO 3
	// getNombresProductos: Dado un umbral de precio, devuelve un conjunto ordenado alfabéticamente con los nombres de todos los productos cuyo precio sea 
	// inferior al umbral indicado. (1 pto)
	
	public SortedSet<String> getNombresProductos(Double umbralPrecio) {
		return getConjuntoCasetas().stream()
				.flatMap(s -> s.getMenu().stream())
				.filter(r -> r.precio() < umbralPrecio)
				.map(Producto::nombre)
				.collect(Collectors.toCollection(TreeSet::new));
	}
	
	// EJERCICIO 4
	// getTopNCasetasPorMusica: Dado el nombre de un producto y un número entero n, devuelve un Map que asocie a cada tipo de música una lista con los nombres 
	// de las n casetas mejor valoradas que incluyan ese producto en su menú. (1,5 ptos)
	
	public Map<String, List<String>> getTopNCasetasPorMusica(String nombreProductoMeDan, Integer n) {
		
		Predicate<CasetaFeria> pred = c -> c.getMenu().stream()
				.anyMatch(r -> r.nombre().equals(nombreProductoMeDan));
		
		return getConjuntoCasetas().stream()
				.filter(pred)
				.collect(Collectors.groupingBy(
						CasetaFeria::getMusica,
						Collectors.collectingAndThen(
								Collectors.toList(),
								casetas -> getTopNCasetas(casetas, n))));
	}
	
	private List<String> getTopNCasetas(List<CasetaFeria> casetas, Integer n) {
		
		Comparator<CasetaFeria> cmp = Comparator.comparing(CasetaFeria::getValoracion);
		
		return casetas.stream()
				.sorted(cmp.reversed())
				.limit(n)
				.map(CasetaFeria::getNombre)
				.collect(Collectors.toList());
	}
	
	// EJERCICIO 5
	// getCalleMasAforo: Devuelve la calle (representada por el primer dígito del número de módulo) que acumula el mayor aforo total sumando el aforo de todas las casetas 
	// situadas en ella. El método debe devolver el carácter que representa ese primer dígito, si no se puede calcular se elevará la excepción NoSuchElementException. (1,5 ptos)
	
	public Character getCalleMasAforo() {
		
		Map<Character, Integer> mapa = getConjuntoCasetas().stream()
				.collect(Collectors.groupingBy(
						cf -> cf.getModulo().toString().charAt(0),
						Collectors.summingInt(CasetaFeria::getAforo)));
		return mapa.entrySet().stream()
				.max(Map.Entry.comparingByValue())
				.map(Map.Entry::getKey)
				.get();
	}
}
