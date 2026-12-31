package ejercicios.clasesabstractas;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestClasesAbstractas {

	public static void main(String[] args) {
		AreaCalculable f = new Circulo("verde", 2.0);
		log.info("Area de {}: {}", f.toString(), f.area());
		
		f = new Triangulo("rojo", 2.0, 3.0);
		log.info("Area de {}: {}", f.toString(), f.area());
	}

}
