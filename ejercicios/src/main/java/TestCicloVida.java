import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestCicloVida {
	
	int n;
	String name;
	
	{
		log.info("n = {}, name = {}", n, name);
	}
	
	public TestCicloVida() {
		n = 1;
		name = "TestCicloVida";
	}
	
	public TestCicloVida(int n, String name) {
		this.n = n;
		this.name = name;
	}
	
	@PostConstruct
	private void postConstruct() {
		log.info("n = {}, name = {}", n, name);
	}
		
	@PreDestroy
	private void onFinalize() {
		log.info("Objeto con nombre {} marcado para eliminación", name);
	}
	
	public static void main(String[] args) {
		TestCicloVida testCicloVida1 = new TestCicloVida();
		TestCicloVida testCicloVida2 = new TestCicloVida(10, "TestCicloVida2");
		
		log.info("testCicloVida1 = {}, testCicloVida2 = {}", testCicloVida1, testCicloVida2);
		
		testCicloVida1 = testCicloVida2; // Asignamos el segundo al primero
		testCicloVida2 = null; // Asignamos null al segundo
		
		log.info("testCicloVida1 = {}, testCicloVida2 = {}", testCicloVida1, testCicloVida2);
		
		// Llama al recolector de basura
		System.gc();
	}
}
