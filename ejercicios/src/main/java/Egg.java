import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Egg {
	
	public Egg() {
		log.info("In constructor");
		number = 5;
		log.info("number set to: {}", number);
	}

	public static void main(String[] args) {
		Egg egg = new Egg();
		log.info("{}", egg.number);
	}

	private int number = 3;
	
	{ 
		log.info("number: {}", number);
		number = 4; 
		log.info("number set to: {}", number);
	} 
}
