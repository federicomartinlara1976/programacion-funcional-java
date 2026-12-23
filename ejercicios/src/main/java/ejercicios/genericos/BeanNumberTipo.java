package ejercicios.genericos;

// No genérica
public class BeanNumberTipo {

	public <T extends BeanNumber<?>> String tipo(T dato) {
		return dato.tipo();
	}
	
}
