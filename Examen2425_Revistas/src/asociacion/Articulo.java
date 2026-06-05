package asociacion;

import utiles.Checkers;

public record Articulo(String titulo, String categoria, Integer paginas) {

	public static final Integer MINIMO_PAGINAS = 10;
	
	public Articulo {
		Checkers.check("R1: El título no puede estar vacío", !titulo.isEmpty());
		Checkers.check("R2: El número de páginas debe ser mayor que 0", paginas > 0);
	}
	
	public Boolean articuloLargo() {
		Boolean res = false;
		if (paginas >= MINIMO_PAGINAS) {
			res = true;
		}
		return res;
	}
}
