package ejercicios.interfaces;

public interface Operaciones {

	default void girar(int grados) {
		System.out.println("Gira " + grados + " grados");
	}
	
	int invertir();
}
