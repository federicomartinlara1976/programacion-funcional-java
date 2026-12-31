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
		BeanNumber<?> b4 = new BeanNumber<>(20);
		
		testGenericos.print(b1);
		testGenericos.print(b2);
		testGenericos.print(b3);
		testGenericos.print(b4);
		
		BeanTipo beanTipo = new BeanTipo();
		log.info("Tipo: {}", beanTipo.tipo(10));
		
		BeanNumberTipo beanNumberTipo = new BeanNumberTipo();
		log.info("Tipo: {}", beanNumberTipo.tipo(b4));
	}

	public void print(Bean<?> bean) {
		log.info("bean: {}", bean);
	}
	
	public void print(BeanNumber<?> bean) {
		log.info("bean numérico: {}", bean);
	}
}
