package feria.test;

import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.stream.Collectors;

import feria.*;

public class TestFeria {

	public static void main(String[] args) {
		
		String rutaCSV = "C:\\Users\\Malisana Fan\\Documents\\ETSII US\\3º\\FP Fundamentos de Programación\\Java\\Examen2425_Casetas\\data\\CSV de la sesión 2";
		List<CasetaFeria> datos = FactoriaFeria.leeCasetaFeria(rutaCSV);
		
		FeriaGestion listaLeida = new FeriaGestion(datos.stream().collect(Collectors.toSet()));

		System.out.println("FACTORÍA = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		System.out.println("Nº de casetas en la feria: " + datos.size());

		// EJERCICIO 1
		System.out.println("\nEJ1 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetPrecioMaxProducto(listaLeida, TipoCaseta.PUBLICA);
		testGetPrecioMaxProducto(listaLeida, TipoCaseta.PRIVADA);
		
		// EJERCICIO 2
		System.out.println("\nEJ2 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetValoracionMediaTipoCasetaAccesible(listaLeida, TipoCaseta.PRIVADA, true);
		testGetValoracionMediaTipoCasetaAccesible(listaLeida, TipoCaseta.PUBLICA, true);
		testGetValoracionMediaTipoCasetaAccesible(listaLeida, TipoCaseta.PRIVADA, false);
		testGetValoracionMediaTipoCasetaAccesible(listaLeida, TipoCaseta.PUBLICA, false);
		
		// EJERCICIO 3
		System.out.println("\nEJ3 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetNombresProductos(listaLeida, 5.00);
		testGetNombresProductos(listaLeida, 10.00);
		
		// EJERCICIO 4
		System.out.println("\nEJ4 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetTopNCasetasPorMusica(listaLeida, "rebujito", 3);
		testGetTopNCasetasPorMusica(listaLeida, "calamares", 3);
		
		// EJERCICIO 5
		System.out.println("\nEJ5 = = = = = = = = = = = = = = = = = = = = = = = = = = = = = =");
		testGetCalleMasAforo(listaLeida);
		
	}
	
	// EJERCICIO 1
	
	private static void testGetPrecioMaxProducto(FeriaGestion listaLeida, TipoCaseta tipoCasetaMeDan) {
		try {
			Map<String, Double> resultado = listaLeida.getPrecioMaxProducto(tipoCasetaMeDan);
			System.out.println("\nEl precio máximo encontrado para cada producto en las casetas de tipo " + tipoCasetaMeDan + " es: " + resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
		
	// EJERCICIO 2
	
	private static void testGetValoracionMediaTipoCasetaAccesible(FeriaGestion listaLeida, TipoCaseta tipoCasetaMeDan, Boolean valorAccesoMeDan) {
		try {
			Double resultado = listaLeida.getValoracionMediaTipoCasetaAccesible(tipoCasetaMeDan, valorAccesoMeDan);
			System.out.println("La valoración media para las casetas con accesibilidad = " + valorAccesoMeDan + " y de tipo " + tipoCasetaMeDan + " es: " + resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// EJERCICIO 3
	
	private static void testGetNombresProductos(FeriaGestion listaLeida, Double umbralPrecio) {
		try {
			SortedSet<String> resultado = listaLeida.getNombresProductos(umbralPrecio);
			System.out.println("Los nombres de los productos cuyo precio no superan en alguna caseta los " + umbralPrecio + " € son:" );
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// EJERCICIO 4
	
	private static void testGetTopNCasetasPorMusica(FeriaGestion listaLeida, String nombreProductoMeDan, Integer n) {
		try {
			Map<String, List<String>> resultado = listaLeida.getTopNCasetasPorMusica(nombreProductoMeDan, n);
			System.out.println("Para el '" + nombreProductoMeDan + "', las top " + n + " casetas por tipo de música son:");
			System.out.println(resultado);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// EJERCICIO 5
	
	private static void testGetCalleMasAforo(FeriaGestion listaLeida) {
		try {
			Character resultado = listaLeida.getCalleMasAforo();
			System.out.println("La calle (dígito inicial del número de módulo) con mayor aforo total es: '" + resultado + "'");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}