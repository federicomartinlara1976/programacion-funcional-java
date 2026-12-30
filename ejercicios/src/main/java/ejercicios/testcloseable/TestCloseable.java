package ejercicios.testcloseable;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestCloseable {

	public static void main(String[] args) {
		try (CloseableObject closeableObject = new CloseableObject("test")) {
			closeableObject.doAction();
		}
	}

}
