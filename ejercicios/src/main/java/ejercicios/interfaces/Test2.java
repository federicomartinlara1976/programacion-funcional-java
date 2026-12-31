package ejercicios.interfaces;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Test2 implements InterfazA, InterfazB {

	@Override
	public void m() {
		log.info("Implementación de Test2");
	}
}
