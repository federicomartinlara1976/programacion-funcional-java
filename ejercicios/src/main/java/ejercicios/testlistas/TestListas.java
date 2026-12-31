package ejercicios.testlistas;

import java.util.ArrayList;
import java.util.List;

import org.assertj.core.util.Arrays;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestListas {

	public static void main(String[] args) {
		try {
			List<Integer> numeros = new ArrayList<>(List.of(1, 3, 5, 7));
			
			numeros.forEach(numero -> log.info("Numero: {}", numero));
			
			// Añadir un numero
			log.info("Añadir 9");
			numeros.add(9);
			numeros.forEach(numero -> log.info("Numero: {}", numero));
			
			// Añadir un numero
			log.info("Añadir 2 en la posición 1");
			numeros.add(1, 2);
			numeros.forEach(numero -> log.info("Numero: {}", numero));
			
			// Cambiar un número
			log.info("Cambiar 9 por 8 en la última posición");
			numeros.set(numeros.size() - 1, 8);
			numeros.forEach(numero -> log.info("Numero: {}", numero));
			
			// Elimina de la lista los números pares
			log.info("Borrar los números pares");
			numeros.removeIf(numero -> numero%2 == 0);
			numeros.forEach(numero -> log.info("Numero: {}", numero));
			
			// ArrayList de cualquier cosa
			log.info("ArrayList de cualquier cosa");
			var data = new ArrayList<>();
			data.add("Help");
			data.add(30);
			data.add("Main name");
			data.forEach(dato -> log.info("{}", dato));
			
			log.info("Cambiar el de la posición 1 por 25");
			data.set(1, 25);
			
			log.info("Eliminar el de la posición 2");
			data.remove(2);
			
			log.info("Cambiar el de la posición 3 por 1000L, va a dar java.lang.IndexOutOfBoundsException");
			data.set(3, 1000L);
		} catch (Exception e) {
			log.error("Error: {}", e.getMessage());
		} finally {
			// Un ultimo ejemplo
			log.info("Lista indeterminada a la que se le asigna un array de cadenas");
			String[] p = {"1", "2", "3"};
			List<?> list2 = new ArrayList<>(Arrays.asList(p));
			list2.forEach(elemento ->log.info("{}", elemento));
		}
	}

}
