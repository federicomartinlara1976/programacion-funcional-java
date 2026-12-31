package ejercicios.testcloseable;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestCloseable {

	public static void main(String[] args) {
		CloseableObject closeableObject = new CloseableObject("test");
		
		try (closeableObject) {
			closeableObject.doAction();
			closeableObject.doIncorrectAction();
		} catch (IllegalArgumentException e) {
			log.error(e.getMessage());
		} finally {
			if (closeableObject.isClosed()) {
				log.info("El objeto se ha cerrado correctamente");
			}
		}
	}

}
