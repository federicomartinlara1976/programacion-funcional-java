import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class StreamTest {

	public static void main(String[] args) {
		List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

		Stream<Integer> numStream = numeros.stream();

		int suma = numStream.filter(n -> n % 2 == 1) // Se obtiene {1, 3, 5}
				.map(n -> n * n) // Se obtiene {1, 9, 25}
				.reduce(0, (n1, n2) -> n1 + n2);

		log.info("La suma de los números impares es {}", suma);

		Stream<Integer> nums = Stream.of(20, 5, 8, 3, 9);
		Stream<Integer> pstNums = nums.parallel();

		log.info("Total: {}", pstNums.filter(n -> n % 2 == 0).peek(n -> log.info("par: {}", n)).count());
		
		// Generar 1000 números aleatorios
		Random random = new Random();

		// Para poder manipularla debe estar en una lista modificable, no inmutable
        List<Integer> numerosAleatorios = new ArrayList<>(random.ints(0, 1001)
                .limit(1000)
                .boxed()
                .collect(Collectors.toList()));
        
        // Quitar los duplicados, sacar los números pares y ordenar
        numerosAleatorios
        	.parallelStream()
        	.distinct()
        	.filter(n -> n%2 == 0)
        	.sorted()
        	.sequential() // une todos los streams paralelos
        	.forEach(n -> log.info("{}", n));
        
        
	}
}
