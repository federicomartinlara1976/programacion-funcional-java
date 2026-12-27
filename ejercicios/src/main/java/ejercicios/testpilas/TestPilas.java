package ejercicios.testpilas;

import java.util.Stack;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestPilas {

	public static void main(String[] args) {
		Stack<Integer> stack = new Stack<>();
		stack.push(1);
		stack.push(3);
		stack.push(5);
		stack.push(7);
		
		log.info("Pila actual, elemento en la cima: {}", stack.peek());
		stack.forEach(e -> log.info("{}", e));
		
		log.info("Añadir 9, 11, 13");
		stack.push(9);
		stack.push(11);
		stack.push(13);
		
		log.info("Pila actual, elemento en la cima: {}", stack.peek());
		stack.forEach(e -> log.info("{}", e));
		
		log.info("Sacar el de la cima (13)");
		Integer num = stack.pop();
		
		log.info("Elemento extraido: {}", num);
		
		log.info("Pila actual, elemento en la cima: {}", stack.peek());
		stack.forEach(e -> log.info("{}", e));
		
		log.info("Vaciar la pila");
		stack.clear();
		
		if (stack.isEmpty()) {
			log.info("La pila está vacía");
		}
	}

}
