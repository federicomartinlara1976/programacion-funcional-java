import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestComplemento1 {

	public static void main(String[] args) {
		int a = 5, b = 10;
		
		log.info("{} {}", ~a, ~b);
	}
}
