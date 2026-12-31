package ejercicios.testherencia;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Clase2 extends Clase1 {

	public Clase2() {
		super();
		log.info("Clase2");
	}
	
	@Override
	public void test() {
		log.info("Clase2:test");
	}
	
	public void test(int value) {
		log.info("Clase2:test con valor {}", value);
	}
}
