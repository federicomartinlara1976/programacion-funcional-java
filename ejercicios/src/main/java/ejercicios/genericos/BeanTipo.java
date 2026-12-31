package ejercicios.genericos;

// No genérica
public class BeanTipo {

	public <T> String tipo(T dato) {
		return dato.getClass().getName();
	}
}
