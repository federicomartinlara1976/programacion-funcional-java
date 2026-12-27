package ejercicios.testcolas;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestColas {

	public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<>(List.of(1, 3, 5, 7));
		
		log.info("Cola actual, primero: {}", queue.peek());
		queue.forEach(e -> log.info("{}", e));
		
		log.info("Añadir 9, 11, 13");
		queue.add(9);
		queue.add(11);
		queue.add(13);
		
		log.info("Cola actual, primero: {}", queue.peek());
		queue.forEach(e -> log.info("{}", e));
		
		log.info("Sacar el primero (1)");
		Integer num = queue.poll();
		
		log.info("Elemento extraido: {}", num);
		
		log.info("Cola actual, primero: {}", queue.peek());
		queue.forEach(e -> log.info("{}", e));
		
		log.info("Vaciar la cola");
		queue.clear();
		
		if (queue.isEmpty()) {
			log.info("La cola está vacía");
		}
	}

}
