package ejercicios.testordenacion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestOrdenacion {

	public static void main(String[] args) {
		
		List<Elemento> elementos = new ArrayList<>();
		List<Elemento1> elementos1 = new ArrayList<>();
		
		try {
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
			
			log.info("Usando el orden natural");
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
			/**
			 * Si le pasamos null en el parámetro de la interfaz,
			 * usará por defecto el orden natural, para ello los
			 * elementos a ordenar deberán implementar Comparable
			 */
			Collections.sort(elementos, null);
			
			log.info("Lista ordenada:");
			elementos.forEach(elemento -> log.info("{}", elemento));
			
			log.info("Sin Comparable");
			elementos1.add(new Elemento1(2));
			elementos1.add(new Elemento1(1));
			elementos1.add(new Elemento1(3));
			elementos1.add(new Elemento1(5));
			elementos1.add(new Elemento1(7));
			elementos1.add(new Elemento1(6));
			elementos1.add(new Elemento1(4));
			elementos1.add(new Elemento1(9));
			elementos1.add(new Elemento1(10));
			elementos1.add(new Elemento1(8));
			
			log.info("Lista desordenada:");
			elementos1.forEach(elemento -> log.info("{}", elemento));
			
			log.info("Ordenar");
			/**
			 * Si le pasamos null en el parámetro de la interfaz,
			 * usará por defecto el orden natural, para ello los
			 * elementos a ordenar deberán implementar Comparable
			 */
			Collections.sort(elementos1, null);
			
			log.info("Lista ordenada:");
			elementos1.forEach(elemento -> log.info("{}", elemento));
		} catch (Exception e) {
			log.error("{}", e.getMessage());
		} finally {
			// Ordenar con lambda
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
			
			log.info("Ordenar usando lambda");
			Collections.sort(elementos, (e1, e2) -> e1.compareTo(e2));
			
			log.info("Lista ordenada:");
			elementos.forEach(elemento -> log.info("{}", elemento));
		}
	}
}
