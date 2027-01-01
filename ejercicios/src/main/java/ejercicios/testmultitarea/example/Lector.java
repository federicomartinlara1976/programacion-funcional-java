package ejercicios.testmultitarea.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@Slf4j
public class Lector implements Runnable {
	
	private CyclicBarrier cyclicBarrier;
	
	private List<Integer> lista;
	
	private String url;

	@Override
	public void run() {
		try {
			Files.lines(Path.of(url)).forEach(n -> lista.add(Integer.valueOf(n)));
			cyclicBarrier.await();
		} catch (IOException | InterruptedException | BrokenBarrierException e) {
			Thread.currentThread().interrupt();
			log.error("ERROR:", e);
		}
	}

}
