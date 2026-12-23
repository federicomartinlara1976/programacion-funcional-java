package ejercicios.genericos;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestGenericos {

	public static void main(String[] args) {
		Bean<String> b1 = new Bean<>("hello");
		Bean<Integer> b2 = new Bean<>(10);
		
		log.info("b1: {}, b2: {}", b1, b2);
	}

}
