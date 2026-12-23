package ejercicios.genericos;

import java.math.BigDecimal;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestGenericos {

	public static void main(String[] args) {
		TestGenericos testGenericos = new TestGenericos();
		
		Bean<String> b1 = new Bean<>("hello");
		BeanNumber<Integer> b2 = new BeanNumber<>(10);
		BeanNumber<BigDecimal> b3 = new BeanNumber<>(BigDecimal.valueOf(Math.PI));
		
		testGenericos.print(b1);
		testGenericos.print(b2);
		testGenericos.print(b3);
	}

	public void print(Bean<?> bean) {
		log.info("bean: {}", bean);
	}
	
	public void print(BeanNumber<?> bean) {
		log.info("bean numérico: {}", bean);
	}
}
