package ejercicios.testcloseable;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CloseableObject implements AutoCloseable {
	
	private final String name;
	
	public CloseableObject(String name) {
		this.name = name;
		log.info("Nuevo objeto creado con nombre {}", name);
	}
	
	public void doAction() {
		log.info("Hacer la acción del objeto {}", name);
	}

	@Override
	public void close() {
		log.info("Cerrando objeto {}", name);
	}

}
