package ejercicios.testordenacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestOrdenacion {

	public static void main(String[] args) {
		List<Elemento> elementos = new ArrayList<>();
		
		elementos.add(new Elemento(2));
		elementos.add(new Elemento(1));
		elementos.add(new Elemento(3));
		elementos.add(new Elemento(5));
		elementos.add(new Elemento(7));
		elementos.add(new Elemento(6));
		elementos.add(new Elemento(4));
		elementos.add(new Elemento(9));
		elementos.add(new Elemento(10));
		elementos.add(new Elemento(8));
		
		log.info("Lista desordenada:");
		elementos.forEach(elemento -> log.info("{}", elemento));
		
		log.info("Ordenar");
		Collections.sort(elementos);
		
		log.info("Lista ordenada:");
		elementos.forEach(elemento -> log.info("{}", elemento));
		
		log.info("Con interfaz Comparator");
		// Reseteamos la lista
		elementos.clear();
		
		elementos.add(new Elemento(2));
		elementos.add(new Elemento(1));
		elementos.add(new Elemento(3));
		elementos.add(new Elemento(5));
		elementos.add(new Elemento(7));
		elementos.add(new Elemento(6));
		elementos.add(new Elemento(4));
		elementos.add(new Elemento(9));
		elementos.add(new Elemento(10));
		elementos.add(new Elemento(8));
		
		log.info("Lista desordenada:");
		elementos.forEach(elemento -> log.info("{}", elemento));
		
		log.info("Ordenar");
		Collections.sort(elementos, new ElementoComparator());
		
		log.info("Lista ordenada:");
		elementos.forEach(elemento -> log.info("{}", elemento));
	}
}
