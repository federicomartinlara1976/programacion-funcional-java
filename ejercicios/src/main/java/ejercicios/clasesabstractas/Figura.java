package ejercicios.clasesabstractas;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class Figura {

	@Getter
	private final String color;
	
	protected Figura(String color) {
		this.color = color;
	}
	
	public abstract double area();
}
