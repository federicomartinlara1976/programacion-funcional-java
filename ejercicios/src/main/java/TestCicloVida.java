import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestCicloVida {
	
	int n;
	String name;
	
	{
		log.info("n = {}", n);
	}
	
	public TestCicloVida() {
		n = 1;
		name = "TestCicloVida";
		log.info("n = {}, name = {}", n, name);
	}
	
	public TestCicloVida(int n, String name) {
		this.n = n;
		this.name = name;
		log.info("n = {}, name = {}", n, name);
	}
		
	@Override
	protected void finalize() {
		log.info("Objeto con nombre {} marcado para eliminación", name);
	}
	
	public static void main(String[] args) {
		TestCicloVida testCicloVida1 = new TestCicloVida();
		TestCicloVida testCicloVida2 = new TestCicloVida(10, "TestCicloVida2");
		
		log.info("testCicloVida1 = {}, testCicloVida2 = {}", testCicloVida1, testCicloVida2);
		
		// Llama al recolector de basura
		System.gc();
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {}
	}
}
