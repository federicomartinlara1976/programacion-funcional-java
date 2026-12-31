package ejercicios.genericos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@ToString
public class BeanNumber<T extends Number> {

	@Getter
	@Setter
	T dato;
	
	public String tipo() {
		return dato.getClass().getName();
	}
}
