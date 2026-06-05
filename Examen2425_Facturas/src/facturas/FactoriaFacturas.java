package facturas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import utiles.Checkers;

public class FactoriaFacturas {
	
	// LECTURA
	
	public static List<Factura> leeFacturas(String ruta) {
		List<Factura> listaFacturas = new ArrayList<Factura>();
		try {
			listaFacturas = Files.lines(Paths.get(ruta))
					.skip(1)
					.map(FactoriaFacturas::parsearFactura)
					.collect(Collectors.toList());
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		return listaFacturas;
	}
	
	// PARSEO
	// Factura parsearFactura(String lineaCSV): crea un objeto de tipo Factura a partir de una cadena de caracteres. La cadena de caracteres debe tener el mismo formato 
	// que las líneas del fichero CSV.
	
	// Número,Fecha,Cliente,País del Cliente,Impuestos,Tipo de Cliente,Productos
	// INV-2024-001,2025-03-26,Brett Schultz,Estados Unidos,6.8,VIP,'[Tostadora - 1373.72 - Hogar]; [Camisa - 1279.23 - Moda]; [Zapatos - 1231.18 - Moda]'
	
	// Factura(String numero, LocalDate fecha, String cliente, String pais, Double impuestos, TipoCliente tipoCliente, List<Producto> listaProductos)
	public static Factura parsearFactura(String lineaCSV) {
		Checkers.checkNoNull(lineaCSV);
		String [] trozos = lineaCSV.split(",");
		Checkers.check("La línea CSV debe tener 7 elementos", trozos.length == 7);
		
		String numero = trozos[0].trim();
		// 2025-03-26
		LocalDate fecha = LocalDate.parse(trozos[1].trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
		String cliente = trozos[2].trim();
		String pais = trozos[3].trim();
		Double impuestos = Double.valueOf(trozos[4].trim());
		TipoCliente tipoCliente = TipoCliente.valueOf(trozos[5].trim());
		List<Producto> listaProductos = parsearProductos(trozos[6].trim());
		
		return new Factura(numero, fecha, cliente, pais, impuestos, tipoCliente, listaProductos);
	}
	
	// '[Tostadora - 1373.72 - Hogar]; [Camisa - 1279.23 - Moda]; [Zapatos - 1231.18 - Moda]'
	
	public static List<Producto> parsearProductos(String listaProductosStr) {
		List<Producto> res = new ArrayList<>();
		String cadenaLimpia = listaProductosStr.replace("'", "");
		String [] cadaProducto = cadenaLimpia.split(";");
		for (String producto: cadaProducto) {
			res.add(parseaProducto(producto.trim()));
		}
		return res;
	}
	
	// Producto(String nombre, Double precio, String categoria)
	// [Tostadora - 1373.72 - Hogar]
	
	public static Producto parseaProducto(String productoStr) {
		String cadenaLimpia = productoStr.replace("[", "").replace("]", "");
		String [] trozos = cadenaLimpia.split("-");
		Checkers.check("Debe haber 3 elementos", trozos.length == 3);
		String nombre = trozos[0].trim();
		Double precio = Double.valueOf(trozos[1].trim());
		String categoria = trozos[2].trim();
		
		return new Producto(nombre, precio, categoria);
	}
}
