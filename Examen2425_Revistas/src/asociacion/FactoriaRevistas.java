package asociacion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import utiles.Checkers;

public class FactoriaRevistas {

	// LECTURA
	
	public static List<Revista> leeRevistas(String ruta) {
		List<Revista> res = new ArrayList<Revista>();
		try {
			res = Files.lines(Paths.get(ruta))
					.map(FactoriaRevistas::parseaRevista)
					.collect(Collectors.toList());
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	// PARSEO
	
	// Revista(String numero, LocalDate fechaPublicacion, Integer ejemplares, Integer paginasFijas, Integer anuncios, List<Articulo> listaArticulos)
	// 200;06/01/2020;512;18;5;[UX en apps - diseño - 10, Análisis forense - seguridad informática - 8, Programar en primaria - educación - 12]
	public static Revista parseaRevista(String lineaCSV) {
		Checkers.checkNoNull(lineaCSV);
		String [] trozos = lineaCSV.split(";");
		Checkers.check("Debe haber 6 elementos", trozos.length == 6);
		String numero = trozos[0].trim();
		LocalDate fechaPublicacion = LocalDate.parse(trozos[1].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		Integer ejemplares = Integer.valueOf(trozos[2].trim());
		Integer paginasFijas = Integer.valueOf(trozos[3].trim());
		Integer anuncios = Integer.valueOf(trozos[4].trim());
		List<Articulo> listaArticulo = parsearArticulos(trozos[5].trim());
		
		return new Revista(numero, fechaPublicacion, ejemplares, paginasFijas, anuncios, listaArticulo);
	}

	// [UX en apps - diseño - 10, Análisis forense - seguridad informática - 8, Programar en primaria - educación - 12]
	private static List<Articulo> parsearArticulos(String listaArticuloStr) {
		List<Articulo> res = new ArrayList<>();
		String cadenaLimpia = listaArticuloStr.replace("[", "").replace("]", "");
		String [] trozos = cadenaLimpia.split(", ");
		for (String trozo: trozos) {
			res.add(parseaArticulo(trozo.trim()));
		}
		return res;
	}

	// Articulo(String titulo, String categoria, Integer paginas)
	// UX en apps - diseño - 10
	private static Articulo parseaArticulo(String articuloStr) {
		Checkers.checkNoNull(articuloStr);
		String [] trozos = articuloStr.split("-");
		Checkers.check("El artículo debe tener 3 elementos", trozos.length == 3);
		String titulo = trozos[0].trim();
		String categoria = trozos[1].trim();
		Integer paginas = Integer.valueOf(trozos[2].trim());
		
		return new Articulo(titulo, categoria, paginas);
	}
}
