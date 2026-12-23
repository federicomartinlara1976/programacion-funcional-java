package ejercicios.interfaces;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Prueba3 {

	public static void main(String[] args) {
		Intercambiable<Integer> intercambio = new CambiarEnteros(10, 20);

		log.info("a: {}, b: {}", intercambio.getA(), intercambio.getB());
		
		intercambio.apply();
		
		log.info("Despues del intercambio a: {}, b: {}", intercambio.getA(), intercambio.getB());
	}

}
