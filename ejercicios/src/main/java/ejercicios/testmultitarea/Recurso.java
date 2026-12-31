package ejercicios.testmultitarea;

import java.util.concurrent.atomic.AtomicInteger;

public interface Recurso {

	void usarRecurso(String nombreHilo) throws InterruptedException;

	AtomicInteger getContador();
}