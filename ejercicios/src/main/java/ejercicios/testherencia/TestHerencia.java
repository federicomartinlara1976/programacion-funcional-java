package ejercicios.testherencia;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestHerencia {

	public static void main(String[] args) {
		Clase3 c3 = new Clase3();
		c3.test();
		
		Clase5 c5 = new Clase5();
		
		Clase1 c1 = new Clase3();
		c1.test();
	}

}
