package ejercicios.enumeraciones;

public enum Dias {
	LUNES(2),
	MARTES(4),
	MIERCOLES(6),
	JUEVES(8),
	VIERNES(10),
	SABADO(12),
	DOMINGO(14);
	
	int data;
	
	Dias(int data) {
		this.data = data;
	}
}
