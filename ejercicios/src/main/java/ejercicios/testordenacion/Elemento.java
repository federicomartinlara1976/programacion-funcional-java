package ejercicios.testordenacion;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@AllArgsConstructor
@EqualsAndHashCode
@ToString
@Slf4j
public class Elemento implements Comparable<Elemento> {

	@Getter
	@Setter
	private Integer valor;

	@Override
	public int compareTo(Elemento elemento) {
		log.info("Comparando {} con {}", this, elemento);
		
		if (this.valor > elemento.getValor())
			return 1;
		else if (this.valor < elemento.getValor())
			return -1;
		else
			return 0;
	}
}
