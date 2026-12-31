package ejercicios.testmultitarea;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

import lombok.Getter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RecursoCompartidoV3 implements Recurso {
	
	/** 
	 * Tiene que ser private y final, para que no pueda
	 * ser modificado de forma externa
	 */
	private final Semaphore semaforo = new Semaphore(1, true);
	
	@Getter
	private AtomicInteger contador = new AtomicInteger(0);

	@SneakyThrows(InterruptedException.class)
    public void usarRecurso(String nombreHilo) {
        semaforo.acquire();

        try {
        	log.info("{} está usando el recurso.", nombreHilo);
            Thread.sleep(1000);
            log.info("Cuenta: {}", contador.incrementAndGet());
        } finally {
        	log.info("{} ha terminado y libera el recurso para que lo use otro.", nombreHilo);
        	semaforo.release();
        }
    }
}
