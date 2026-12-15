import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Chick {

	private String name = "Fluffy";

	{ log.info("setting field"); }

	public Chick() {
		name = "Tiny";
		log.info("setting constructor");
	}

	public static void main(String[] args) {
		Chick chick = new Chick();
		log.info(chick.name); 
	} 
}
