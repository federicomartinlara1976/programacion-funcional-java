package ejercicios.testmultitarea;

import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestBarrier {

	public static void main(String[] args) {
		List<Integer> lista = new CopyOnWriteArrayList<>();
		
		ExecutorService service = Executors.newFixedThreadPool(5);
		
		/**
		 * Bloquea por pares, es decir, se bloquean el primer hilo y cuando haya 
		 * terminado el segundo se desbloquean los dos
		 */
		CyclicBarrier barrier = new CyclicBarrier(2, () -> {
			log.info("{}", lista);
		});
		
		/** 
		 * Se lanzan 5 hilos, por tanto no son pares, el último hilo se va a quedar en espera siempre
		 * y por tanto el programa nunca termina
		 */
		IntStream.range(0, 5).forEach(n -> service.execute(() -> {
			try {
				lista.add(n);
				barrier.await();
			} catch (InterruptedException | BrokenBarrierException e) {
				Thread.currentThread().interrupt();
				log.error("ERROR: ", e);
			}
		}));
		
		service.shutdown();
	}

}
