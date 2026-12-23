package ejercicios.clasesabstractas;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class Figura implements AreaCalculable {

	@Getter
	private final String color;
	
	protected Figura(String color) {
		this.color = color;
	}
}
