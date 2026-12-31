package ejercicios.testmultitarea;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestMultitareaV3 {

	public static void main(String[] args) {
		Recurso recurso = new RecursoCompartidoV3();
		ExecutorService executor = Executors.newFixedThreadPool(10);

		List<Future<AtomicInteger>> cuentas = new ArrayList<>();

		try {
			for (int i = 1; i <= 10; i++) {
				String nombre = "Hilo-" + i;

				Future<AtomicInteger> cuenta = executor.submit(() -> {
					/** 
					 * Usa el recurso 5 veces, pero sólo 1 vez en cada iteración, así se
					 * puede ver cómo se van alternando los hilos en su uso 
					 */
					for (int j = 0; j < 5; j++) {
						recurso.usarRecurso(nombre);
					}

					return recurso.getContador();
				});

				log.info("Añadir cuenta de {} para ver los resultados", nombre);
				cuentas.add(cuenta);
			}

			for (int i = 0; i < cuentas.size(); i++) {
				String nombre = "Hilo-" + (i + 1);

				try {
					AtomicInteger valor = cuentas.get(i).get();
					log.info("Valor de la cuenta para {}: {}", nombre, valor);
				} catch (ExecutionException e) {
					log.error("Error ejecutando " + nombre, e.getCause());
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					break;
				}
			}
		} finally {
			executor.shutdown();
		}

//        try {
//        	if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
//                executor.shutdownNow();
//            }
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
	}

}
