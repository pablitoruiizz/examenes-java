package feria;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import utiles.Checkers;

public class FactoriaFeria {

	// LECTURA
	public static List<CasetaFeria> leeCasetaFeria(String ruta) {
		List<CasetaFeria> resultado = new ArrayList<CasetaFeria>();
		try {
			resultado = Files.lines(Paths.get(ruta))
					.map(FactoriaFeria::parseaCaseta)
					.collect(Collectors.toList());
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		return resultado;
	}
	
	// PARSEO
	
	// ﻿EL 88 DE COSTILLARES;publica;113;150;rebujito - 7.5 , tortilla patatas - 10 , jamon - 20;flamenco;si;87
	// CasetaFeria(String nombre, TipoCaseta tipoCaseta, Integer modulo, Integer aforo, Set<Producto> menu, String musica, Boolean accesoAdaptado, Double valoracion)
	public static CasetaFeria parseaCaseta(String lineaCSV) {
		Checkers.checkNoNull(lineaCSV);
		String [] trozos = lineaCSV.split(";");
		Checkers.check("La línea debe tener 8 elementos", trozos.length == 8);
		
		String nombre = trozos[0].trim();
		TipoCaseta tipoCaseta = TipoCaseta.valueOf(trozos[1].toUpperCase().trim());
		Integer modulo = Integer.valueOf(trozos[2].trim());
		Integer aforo = Integer.valueOf(trozos[3].trim());
		Set<Producto> menu = parseaMenu(trozos[4].trim());
		String musica = trozos[5].trim();
		Boolean accesoAdaptado = parseaAccesoAdaptado(trozos[6].trim());
		Double valoracion = Double.valueOf(trozos[7].trim());
		
		return new CasetaFeria(nombre, tipoCaseta, modulo, aforo, menu, musica, accesoAdaptado, valoracion);
	}

	private static Boolean parseaAccesoAdaptado(String accesoAdaptadoStr) {
		Boolean res = null;
		if (accesoAdaptadoStr.equalsIgnoreCase("si")) {
			res = true;
		}
		else {
			res = false;
		}
		return res;
	}

	// rebujito - 7.5 , tortilla patatas - 10 , jamon - 20
	private static Set<Producto> parseaMenu(String menuStr) {
		Set<Producto> res = new HashSet<>();
		String [] trozos = menuStr.split(",");
		for (String trozo: trozos) {
			res.add(parseaProducto(trozo.trim()));
		}
		return res;
	}

	// rebujito - 7.5
	// Producto(String nombre, Double precio)
	private static Producto parseaProducto(String productoStr) {
		String [] trozos = productoStr.split("-");
		Checkers.check("Debe haber dos elementos", trozos.length == 2);
		String nombre = trozos[0].trim();
		Double precio = Double.valueOf(trozos[1].trim());
		
		return new Producto(nombre, precio);
	}
}