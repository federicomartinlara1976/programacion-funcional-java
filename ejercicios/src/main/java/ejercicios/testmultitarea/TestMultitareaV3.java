package ejercicios.testmultitarea;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestMultitareaV3 {

	public static void main(String[] args) {
		Recurso recurso = new RecursoCompartidoV2();
		ExecutorService executor = Executors.newFixedThreadPool(10);

        try {
            for (int i = 1; i <= 10; i++) {
            	try {
	                String nombre = "Hilo-" + i;
	
	                // Si devolvemos un resultado, tenemos que usar un Callable
	                Future<Integer> cuenta = executor.submit(() -> {
	                    try {
	                        recurso.usarRecurso(nombre);
	                    } catch (InterruptedException e) {
	                        Thread.currentThread().interrupt();
	                    }
	                    
						return recurso.getContador();
	                });

	                // Por si queremos monitorizar la espera
//	                while (!cuenta.isDone()) {
//	                	log.debug("{} está esperando para resultado", nombre);
//	                }
	                
	                log.info("Valor de la cuenta para {}: {}", nombre, cuenta.get());
            	} catch (ExecutionException | InterruptedException e) {
            		log.error(e.getMessage());
            		Thread.currentThread().interrupt();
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
