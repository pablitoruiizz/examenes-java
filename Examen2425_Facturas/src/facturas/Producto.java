package facturas;

import utiles.Checkers;

public record Producto(String nombre, Double precio, String categoria) {
	
	public Producto {
		Checkers.check("R1: El precio no puede ser negativo", precio >= 0.0);
		Checkers.check("R2: El nombre no puede superar los 100 caracteres", nombre.length() <= 100);
	}
}
