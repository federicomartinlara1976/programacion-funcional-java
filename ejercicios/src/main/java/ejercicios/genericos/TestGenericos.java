package ejercicios.genericos;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestGenericos {

	public static void main(String[] args) {
		TestGenericos testGenericos = new TestGenericos();
		
		Bean<String> b1 = new Bean<>("hello");
		Bean<Integer> b2 = new Bean<>(10);
		
		testGenericos.print(b1);
		testGenericos.print(b2);
	}

	public void print(Bean<?> bean) {
		log.info("bean: {}", bean);
	}
}
