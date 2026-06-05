package facturas.test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import facturas.*;

public class TestEstadisticasFacturas {

	public static void main(String[] args) {
		String rutaCSV = "C:\\Users\\Malisana Fan\\Documents\\ETSII US\\3º\\FP Fundamentos de Programación\\Java\\Examen2425_Facturas\\data\\CSV de la sesión 1";
		List<Factura> datos = FactoriaFacturas.leeFacturas(rutaCSV);
		
		EstadisticasFacturas listaLeida = new EstadisticasFacturas(datos.stream());
		
		// EJERCICIO 1
		System.out.println("EJ4.1 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetPrecioTotalNFacturasMasRecientesCliente(listaLeida, "Gary Santiago", 3);
		testGetPrecioTotalNFacturasMasRecientesCliente(listaLeida, "Lisa Byrd", 2);

		// EJERCICIO 2
		System.out.println("\nEJ4.2 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetProductoMasCaroPosteriorFecha(listaLeida, LocalDate.of(2025, 2, 1));
		
		// EJERCICIO 3
		System.out.println("\nEJ4.3 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetNumeroDeCategoriasDistintasPorCliente(listaLeida);
		
		// EJERCICIO 4
		System.out.println("\nEJ4.4 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetPorcentajeFacturasDePaisPorTipoCliente(listaLeida, "Estados Unidos");
		testGetPorcentajeFacturasDePaisPorTipoCliente(listaLeida, "España");
		
		// EJERCICIO 5
		System.out.println("\nEJ4.5 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetGastoTotalSuperiorUmbralPorClienteConCategoria(listaLeida, "Muebles", 8000);
		testGetGastoTotalSuperiorUmbralPorClienteConCategoria(listaLeida, "Electrónica", 8000);
	}
	
	// EJERCICIO 1
	
	private static void testGetPrecioTotalNFacturasMasRecientesCliente(EstadisticasFacturas listaLeida, String nombreClienteMeDan, Integer n) {
		try {
			List<Double> resultado = listaLeida.getPrecioTotalNFacturasMasRecientesCliente(nombreClienteMeDan, n);
			System.out.println("\nLos precios totales de las " + n + " últimas facturas del cliente " + nombreClienteMeDan + " son: ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			System.out.println(">>> Excepción capturada ejercicio 1: " + e.getMessage());
		}
	}

	// EJERCICIO 2
	
	private static void testGetProductoMasCaroPosteriorFecha(EstadisticasFacturas listaLeida, LocalDate fechaMeDan) {
		try {
			Producto resultado = listaLeida.getProductoMasCaroPosteriorFecha(fechaMeDan);
			System.out.println("\nEl producto más caro de las facturas posteriores a " + fechaMeDan + " es: ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			System.out.println(">>> Excepción capturada ejercicio 2: " + e.getMessage());
		}
	}
	
	// EJERCICIO 3
	
	private static void testGetNumeroDeCategoriasDistintasPorCliente(EstadisticasFacturas listaLeida) {
		try {
			SortedMap<String, Integer> resultado = listaLeida.getNumeroDeCategoriasDistintasPorCliente();
			System.out.println("\nEl número de categorías distintas por cliente es ");
			System.out.println(resultado);
		}
		catch (Exception e) {
			System.out.println(">>> Excepción capturada ejercicio 3: " + e.getMessage());
		}
	}
	
	// EJERCICIO 4
	
	private static void testGetPorcentajeFacturasDePaisPorTipoCliente(EstadisticasFacturas listaLeida, String paisMeDan) {
		try {
			SortedMap<TipoCliente, Double> resultado = listaLeida.getPorcentajeFacturasDePaisPorTipoCliente(paisMeDan);
			System.out.println("\nEl porcentaje de facturas por tipo de cliente del país " + paisMeDan + " es:");
			System.out.println(resultado);
		}
		catch (Exception e) {
			System.out.println(">>> Excepción capturada ejercicio 4: " + e.getMessage());
		}
	}
	
	// EJERCICIO 5
	
	private static void testGetGastoTotalSuperiorUmbralPorClienteConCategoria(EstadisticasFacturas listaLeida, String categoriaMeDan, Integer umbral) {
		try {
			Map<String, Double> resultado = listaLeida.getGastoTotalSuperiorUmbralPorClienteConCategoria(categoriaMeDan, umbral);
			System.out.println("\nEl gasto total de los clientes que superan el umbral " + umbral + " en las facturas con al menos un producto de la categoría " +
			categoriaMeDan + " es: " + resultado);
		}
		catch (Exception e) {
			System.out.println(">>> Excepción capturada ejercicio 5: " + e.getMessage());
		}
	}
}
