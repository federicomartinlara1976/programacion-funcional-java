package ejercicios.testmultitarea;

import org.assertj.core.util.Arrays;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestMultitarea {

	public static void main(String[] args) {
		RecursoCompartido recurso = new RecursoCompartido();
        Thread[] hilos = new Thread[3];

        for (int i = 0; i < hilos.length; i++) {
            String nombre = "Hilo-" + (i + 1);

            hilos[i] = new Thread(() -> {
                try {
                    recurso.usarRecurso(nombre);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, nombre);

            hilos[i].start();
        }

        Arrays.asList(hilos).forEach(hilo -> {
        	try {
        		((Thread) hilo).join();
        	} catch (InterruptedException e) {
        		Thread.currentThread().interrupt();
        	}
        });
        
	}

}
