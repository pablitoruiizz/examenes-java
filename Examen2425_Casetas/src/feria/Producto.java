package feria;

import utiles.Checkers;

public record Producto(String nombre, Double precio) {
	
	public Producto {
		Checkers.checkNoNull(nombre, precio);
		Checkers.check("R2: El precio debe ser positivo", precio > 0.0);
	}
}
