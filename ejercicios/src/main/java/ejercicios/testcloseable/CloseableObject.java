package ejercicios.testcloseable;

import lombok.Getter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CloseableObject implements AutoCloseable {
	
	private final String name;
	
	@Getter
	private boolean closed;
	
	public CloseableObject(String name) {
		this.name = name;
		closed = false;
		log.info("Nuevo objeto creado con nombre {}", name);
	}
	
	public void doAction() {
		log.info("Hacer la acción del objeto {}", name);
	}
	
	@SneakyThrows
	public void doIncorrectAction() {
		log.info("Hacer la acción incorrecta del objeto {}", name);
		throw new IllegalArgumentException("Error!");
	}

	@Override
	public void close() {
		log.info("Cerrando objeto {}", name);
		closed = true;
	}

}
