package ejercicios.clasesanidadas;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Prueba {

	public static void main(String[] args) {
		Externa externa = new Externa();
		
		Externa.Interna interna = externa.new Interna();
		Externa.InternaEstatica interEstatica = new Externa.InternaEstatica();
		
		log.info("{}", externa);
		log.info("{}", interna);
		log.info("{}", interEstatica);
		
		externa.metodo();
		
		Runnable runnable = new Runnable() {

			@Override
			public void run() {
				log.info("run!");
			}
			
		};
		
		runnable.run();
		
		// con lambda
		runnable = () -> {
			log.info("run desde un lambda!");
		};
		
		runnable.run();
	}

}
