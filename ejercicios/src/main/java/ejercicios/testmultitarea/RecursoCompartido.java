package ejercicios.testmultitarea;

import java.util.concurrent.atomic.AtomicInteger;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RecursoCompartido implements Recurso {
	
	private boolean enUso = false;
	
	@Getter
	private AtomicInteger contador = new AtomicInteger(0);

    @Override
	public void usarRecurso(String nombreHilo) throws InterruptedException {
        synchronized (this) {
            while (enUso) {
                log.info("{} está esperando...", nombreHilo);
                wait();
            }
            enUso = true;
        }

        try {
            log.info("{} está usando el recurso.", nombreHilo);
            Thread.sleep(1000);
            log.info("Cuenta: {}", contador.incrementAndGet());
        } finally {
            synchronized (this) {
                enUso = false;
                log.info("{} ha terminado y libera el recurso.", nombreHilo);
                notifyAll();
            }
        }
    }
}
