package ejercicios.clasesanidadas;

import lombok.Getter;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ToString
public class Externa {
	
	@Getter
	private InternaPrivada internaPrivada;
	
	public Externa() {
		log.info("Instancia de Externa");
		
		internaPrivada = new InternaPrivada();
	}
	
	@ToString
	class Interna {
		
		public Interna() {
			log.info("Instancia de Interna dentro de Externa");
		}
	}
	
	@ToString
	static class InternaEstatica {
		public InternaEstatica() {
			log.info("Instancia de InternaEstatica dentro de Externa");
		}
	}
	
	private class InternaPrivada {
		public InternaPrivada() {
			log.info("Instancia de Interna privada dentro de Externa");
		}
	}
	
	void metodo() {
		class Local {
			public Local() {
				log.info("Instancia de Local dentro de metodo()");
			}
			
			public void doAction() {
				log.info("Local:doAction()");
			}
		}
		
		Local local = new Local();
		local.doAction();
	}
}
