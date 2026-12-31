package ejercicios.testherencia;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Clase5 extends Clase4 {
	
	Clase5(int value) {
		super(value);
		log.info("Clase5 con valor {}", value);
	}

	Clase5() {
		this(10);
	}
}
