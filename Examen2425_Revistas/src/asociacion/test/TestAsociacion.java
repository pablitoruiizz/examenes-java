package asociacion.test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import asociacion.*;

public class TestAsociacion {

	public static void main(String[] args) {
		
		String rutaCSV = "C:\\Users\\Malisana Fan\\Documents\\ETSII US\\3º\\FP Fundamentos de Programación\\Java\\Examen2425_Revistas\\data\\revistas_informatica.csv";
		List<Revista> datos = FactoriaRevistas.leeRevistas(rutaCSV);
		
		AsociacionUniversitaria listaLeida = new AsociacionUniversitaria("AAA", 2005, "US", datos);

		System.out.println("Factoría ============================================================");
		System.out.println("Número de revistas publicadas por la Asociación: " + datos.size());
		
		// EJERCICIO 1
		System.out.println("\nEjercicio 1 ============================================================");
		testGetTotalPaginasPorCategoria(listaLeida, 2024);
		testGetTotalPaginasPorCategoria(listaLeida, null);
		
		// EJERCICIO 2
		System.out.println("\nEjercicio 2 ============================================================");
		testGetTitulosOrdenados(listaLeida, "red");
		
		// EJERCICIO 3
		System.out.println("\nEjercicio 3 ============================================================");
		testGetMaxArticulosPorExtension(listaLeida, LocalDate.of(2020, 01, 01), LocalDate.of(2025, 06, 30));
		
		// EJERCICIO 4
		System.out.println("\nEjercicio 4 ============================================================");
		testGetPorcentajePaginasPorCategoria(listaLeida);
		
		// EJERCICIO 5
		System.out.println("\nEjercicio 5 ============================================================");
		testGetNumerosArticulosLargos(listaLeida);
		
		
		
	}

	// EJERCICIO 1
	
	public static void testGetTotalPaginasPorCategoria(AsociacionUniversitaria listaLeida, Integer añoMeDan) {
		try {
			Map<String, Integer> resultado = listaLeida.getTotalPaginasPorCategoria(añoMeDan);
			System.out.println("\nA partir del año " + añoMeDan + ", el número total de páginas por categoría es:");
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// EJERCICIO 2
	
	public static void testGetTitulosOrdenados(AsociacionUniversitaria listaLeida, String cadenaMeDan) {
		try {
			List<String> resultado = listaLeida.getTitulosOrdenados(cadenaMeDan);
			System.out.println("Títulos ordenados de artículos que contienen la cadena '" + cadenaMeDan + "': ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// EJERCICIO 3
	
	public static void testGetMaxArticulosPorExtension(AsociacionUniversitaria listaLeida, LocalDate fechaMeDan1, LocalDate fechaMeDan2) {
		try {
			SortedMap<Extension, Integer> resultado = listaLeida.getMaxArticulosPorExtension(fechaMeDan1, fechaMeDan2);
			System.out.println("Entre las fechas " + fechaMeDan1 + " y " + fechaMeDan2 + ", el máximo número de artículos por extensión es: ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// EJERCICIO 4
	
	public static void testGetPorcentajePaginasPorCategoria(AsociacionUniversitaria listaLeida) {
		try {
			Map<String, Double> resultado = listaLeida.getPorcentajePaginasPorCategoria();
			System.out.println("El porcentaje de páginas por categoría es: ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
		
	// EJERCICIO 5
	
	public static void testGetNumerosArticulosLargos(AsociacionUniversitaria listaLeida) {
		try {
			List<String> resultado = listaLeida.getNumerosArticulosLargos();
			System.out.println("Los números que tienen al menos dos artículos largos de categorías diferentes son: ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}	
}