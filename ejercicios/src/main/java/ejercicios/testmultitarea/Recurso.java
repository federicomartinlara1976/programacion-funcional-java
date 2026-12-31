package ejercicios.testmultitarea;

public interface Recurso {

	void usarRecurso(String nombreHilo) throws InterruptedException;

	Integer getContador();
}