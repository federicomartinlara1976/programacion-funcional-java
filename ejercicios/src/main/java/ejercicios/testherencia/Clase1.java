package ejercicios.testherencia;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Clase1 {

	public Clase1() {
		log.info("Clase1");
	}
	
	public Clase1(int value) {
		log.info("Clase1 con valor {}", value);
	}
	
	public void test() {
		log.info("Clase1:test");
	}
}
