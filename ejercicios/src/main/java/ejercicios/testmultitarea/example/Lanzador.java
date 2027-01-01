package ejercicios.testmultitarea.example;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CyclicBarrier;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Lanzador {

	public static void main(String[] args) {
		List<Integer> lista = new CopyOnWriteArrayList<>();
		CyclicBarrier cyclicBarrier = new CyclicBarrier(3, () -> {
			log.info("Suma: {}", lista.stream().mapToInt(n -> n).sum());
		});

		for (int i = 1; i <= 3; i++) {
			new Thread(new Lector(cyclicBarrier, lista, "numbers"+i+"txt")).start();
		}
	}

}
