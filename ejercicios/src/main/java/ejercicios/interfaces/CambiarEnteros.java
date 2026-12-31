package ejercicios.interfaces;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@AllArgsConstructor
public class CambiarEnteros implements Intercambiable<Integer> {

	@Getter
	@Setter
	private Integer a;
	
	@Getter
	@Setter
	private Integer b;
}
