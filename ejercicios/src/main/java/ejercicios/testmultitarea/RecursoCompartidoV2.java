package ejercicios.testmultitarea;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import lombok.Getter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RecursoCompartidoV2 implements Recurso {
	
	/** 
	 * Tiene que ser private y final, para que no pueda
	 * ser modificado de forma externa
	 */
	private final Lock lock = new ReentrantLock();
	
	@Getter
	private AtomicInteger contador = new AtomicInteger(0);

	@SneakyThrows(InterruptedException.class)
    public void usarRecurso(String nombreHilo) {
		lock.lock();
		
        try {
        	log.info("{} está usando el recurso.", nombreHilo);
            Thread.sleep(1000);
            log.info("Cuenta: {}", contador.incrementAndGet());
        } finally {
        	log.info("{} ha terminado y libera el recurso.", nombreHilo);
            lock.unlock();
        }
    }
}
