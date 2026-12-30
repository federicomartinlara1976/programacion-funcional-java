package ejercicios.testmultitarea;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RecursoCompartido {
	
	private boolean enUso = false;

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
        } finally {
            synchronized (this) {
                enUso = false;
                log.info("{} ha terminado y libera el recurso.", nombreHilo);
                notifyAll();
            }
        }
    }
}
