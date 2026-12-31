package ejercicios.enumeraciones;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Prueba {

	public static void main(String[] args) {
		Dias dia = Dias.MIERCOLES;
		
		log.info("Dia: {}", dia);
		
		switch (dia) {
		case LUNES: 
			log.info("El día es Lunes, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		case MARTES:
			log.info("El día es Martes, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		case MIERCOLES:
			log.info("El día es Miércoles, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		case JUEVES:
			log.info("El día es Jueves, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		case VIERNES:
			log.info("El día es Viernes, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		case SABADO:
			log.info("El día es Sábado, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		case DOMINGO:
			log.info("El día es Domingo, con el dato {}, ordinal: {}", dia.data, dia.ordinal());
			break;
		default:
			log.info("No es un día de la semana");
		}
		
		for (Dias d : Dias.values()) {
			log.info("El día es {}, con el dato {}, ordinal: {}", d, d.data, d.ordinal());
		}
	}

}
