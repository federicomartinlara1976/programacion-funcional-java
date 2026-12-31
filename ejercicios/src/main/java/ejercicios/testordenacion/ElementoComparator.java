package ejercicios.testordenacion;

import java.util.Comparator;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ElementoComparator implements Comparator<Elemento> {

	@Override
	public int compare(Elemento arg0, Elemento arg1) {
		log.info("Comparando {} con {}", arg0, arg1);
		
		return arg0.compareTo(arg1);
	}

}
