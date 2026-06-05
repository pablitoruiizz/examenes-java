package asociacion;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class AsociacionUniversitaria extends Asociacion {

	// Propiedades
	private String universidad;
	
	// Constructor
	public AsociacionUniversitaria(String nombre, Integer año, String universidad, List<Revista> listaRevistas) {
		super(nombre, año, listaRevistas);
		this.universidad = universidad;
	}

	// Representación como cadena - toString - Añadiendo nombre de la universidad entre paréntesis y todas las revistas separadas por un salto de línea.
	@Override
	public String toString() {
		String s = getListaRevistas().stream()
				.map(Object::toString)
				.collect(Collectors.joining("\n"));
		return super.toString() + "(" + universidad + ")" + "\n" + s;
	}

	// TRATAMIENTOS SECUENCIALES
	
	// EJERCICIO 1
	// getTotalPaginasPorCategoria: dado un año, devuelve un Map que, a cada categoría de los artículos publicados en las revistas posteriores a ese año, 
	// le hace corresponder el número total de páginas de los artículos de esa categoría. Si el año es null, se tendrán en cuenta todas las revistas. 
	// Implemente este método con bucles. (1,5 ptos)
	
	public Map<String, Integer> getTotalPaginasPorCategoria(Integer añoMeDan) {
		
		Map<String, Integer> res = new HashMap<>();
		
		for (Revista cadaRevista: getListaRevistas()) {
			
			if (añoMeDan == null || cadaRevista.getFechaPublicacion().getYear() > añoMeDan) {
				
				for (Articulo cadaArticulo: cadaRevista.getListaArticulos()) {
					String clave = cadaArticulo.categoria();
					Integer valor = cadaArticulo.paginas();
					
					if (!res.containsKey(clave)) {
						res.put(clave, valor);
					}
					else {
						res.put(clave, res.get(clave) + valor);
					}
				}
			}
		}
		return res;
	}
	
	// EJERCICIO 2
	// getTitulosOrdenados: dada una cadena, devuelve una lista con los títulos de todos los artículos que contengan en su título esa cadena, sin repetir ningún título. 
	// La lista estará ordenada por número de páginas de mayor a menor, y a igualdad de número de páginas por categoría en orden ascendente. Al buscar la cadena no se distinguirá 
	// entre mayúsculas y minúsculas. (1 punto)
	
	public List<String> getTitulosOrdenados(String cadenaMeDan) {
		
		Comparator<Articulo> cmp = Comparator.comparing(Articulo::paginas).reversed()
				.thenComparing(Comparator.comparing(Articulo::categoria));
		
		return getListaRevistas().stream()
				.flatMap(f -> f.getListaArticulos().stream())
				.filter(x -> x.titulo().toLowerCase().contains(cadenaMeDan.toLowerCase()))
				.sorted(cmp)
				.map(Articulo::titulo)
				.distinct()
				.collect(Collectors.toList());
	}
		
	// EJERCICIO 3
	// getMaxArticulosPorExtension: dadas dos fechas, devuelve un SortedMap que, a cada extensión de las revistas cuya fecha de publicación sea igual o posterior 
	// a la primera y anterior a la segunda, le hace corresponder el número máximo de artículos de las revistas que tienen esa extensión. Las claves del SortedMap 
	// estarán ordenadas ascendentemente (1 punto)
	
	
	public SortedMap<Extension, Integer> getMaxArticulosPorExtension(LocalDate fechaMeDan1, LocalDate fechaMeDan2) {
		
		Comparator<Revista> cmp = Comparator.comparing(f -> f.getListaArticulos().size());
		
		return getListaRevistas().stream()
				.filter(d -> !d.getFechaPublicacion().isBefore(fechaMeDan1) && d.getFechaPublicacion().isBefore(fechaMeDan2))
				.collect(Collectors.groupingBy(
						Revista::getExtension,
						TreeMap::new,
						Collectors.collectingAndThen(
								Collectors.maxBy(cmp),
								o -> o.get().getListaArticulos().size())));
	}
	
	// EJERCICIO 4
	// getPorcentajePaginasPorCategoria: devuelve un Map que, a cada categoría de los artículos, le hace corresponder el porcentaje de páginas de los artículos de esa categoría 
	// respecto al total de páginas de los artículos de todas las categorías. Reutilice el método getTotalPaginasPorCategoria. (1 punto)
	
	public Map<String, Double> getPorcentajePaginasPorCategoria() {
		
		Map<String, Integer> aux = getTotalPaginasPorCategoria(null);
		
		Integer totalPaginas = aux.values().stream()
				.mapToInt(s -> s)
				.sum();
		
		return aux.keySet().stream()
				.collect(Collectors.toMap(
						k -> k,
						k -> aux.get(k) * 100. / totalPaginas));
	}
	
	// EJERCICIO 5
	// getNumerosArticulosLargos: devuelve una lista con los números de las revistas (ordenados por fecha de publicación) que tengan al menos dos artículos largos 
	// de categorías diferentes. (1,5 puntos)
	
	public List<String> getNumerosArticulosLargos() {
		return getListaRevistas().stream()
				.filter(r -> r.getListaArticulos().stream()
						.filter(Articulo:: articuloLargo)
						.map(Articulo::categoria)
						.distinct()
						.count() >= 2)
				.sorted(Comparator.comparing(Revista::getFechaPublicacion))
				.map(Revista::getNumero)
				.collect(Collectors.toList());
	}	
}
