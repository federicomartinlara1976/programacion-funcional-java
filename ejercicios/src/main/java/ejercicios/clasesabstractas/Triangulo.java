package ejercicios.clasesabstractas;

import lombok.ToString;

@ToString
public class Triangulo extends Figura {
	
	private final double base;
	
	private final double altura;

	public Triangulo(String color, double base, double altura) {
		super(color);
		this.base = base;
		this.altura = altura;
	}

	@Override
	public double area() {
		return base * altura / 2;
	}

}
