package ejercicios.testherencia;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Clase3 extends Clase2 {

	public Clase3() {
		super();
		log.info("Clase3");
	}
	
	@Override
	public void test() {
		log.info("Clase3:test");
	}
}
