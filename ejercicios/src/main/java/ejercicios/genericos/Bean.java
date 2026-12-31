package ejercicios.genericos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@ToString
public class Bean<T> {

	@Getter
	@Setter
	T dato;
}
