package ejercicios.interfaces;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
public class CambiarEnteros implements Intercambiable<Integer> {

	@Getter
	@Setter
	private Integer a;
	
	@Getter
	@Setter
	private Integer b;

	public CambiarEnteros(Integer a, Integer b) {
		super();
		this.a = a;
		this.b = b;
	}
}
