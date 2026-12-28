package ejercicios.testordenacion;

import java.util.Comparator;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ElementoComparator implements Comparator<Elemento> {

	@Override
	public int compare(Elemento arg0, Elemento arg1) {
		log.info("Comparando {} con {}", arg0, arg1);
		
		if (arg0.getValor() > arg1.getValor())
			return 1;
		else if (arg0.getValor() < arg1.getValor())
			return -1;
		else
			return 0;
	}

}
