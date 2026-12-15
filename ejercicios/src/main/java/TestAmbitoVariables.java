import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestAmbitoVariables {

	@Getter
	int n; // Variable miembro o atributo, se inicializa por defecto
	
	{
		log.info("n = {}", n);
	}
	
	public void metodo() {
		int c = 10, n = 10; // variables locales
		log.info("Dentro de metodo(): c = {}, n = {}", c, n);
		this.n = n; // asignamos el valor de la variable local n a la variable miembro
	}
	
	public static void main(String[] args) {
		TestAmbitoVariables testAmbitoVariables = new TestAmbitoVariables();
		testAmbitoVariables.metodo(); // Llamamos al método
		log.info("El valor de n de la clase TestAmbitoVariables es: {}", testAmbitoVariables.getN());
		
		Object ob = new Object();
		log.info("La referencia del objeto ob es {}", ob);
	}

}
