import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class StreamTest {

	public static void main(String[] args) {
		List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);
		
		Stream<Integer> numStream = numeros.stream();
		
		int suma = numStream
				.filter(n -> n % 2 == 1) // Se obtiene {1, 3, 5}
				.map(n -> n * n) // Se obtiene {1, 9, 25}
				.reduce(0, (n1, n2) -> n1 + n2);
		
		log.info("La suma de los números impares es {}", suma);
		
		Stream<Integer> nums = Stream.of(20, 5, 8, 3, 9);
		
		log.info("Total: {}", 
				nums.
					filter(n -> n%2 == 0)
					.peek(n -> log.info("par: {}", n)).count());
	}
}
