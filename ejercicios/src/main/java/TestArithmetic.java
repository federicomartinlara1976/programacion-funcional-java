import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestArithmetic {
	
	public static void main(String[] args) {
		try {
			int numero = 5 / 0;
			log.info("numero: {}", numero); // No se llega a ejecutar debido a la excepción
		} catch (ArithmeticException e) {
			log.error("Ha intentado dividir un número por 0");
		} finally {
			double resultado = 3 / 0.0;
			log.info("Resultado 3 / 0.0: {}", resultado);
		}
	}

}
