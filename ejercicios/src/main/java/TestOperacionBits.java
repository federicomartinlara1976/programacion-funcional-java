import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestOperacionBits {

	public static void main(String[] args) {
		int a = 12, b = 9, c = 4;
		
		log.info("{}", ((a|b^c) < 10 & c < 5));
		
		a = 2; 							// 0010
		b = ~a;							// 1101
		c = a^b;						// 1111
		boolean d = a < b & a > c++;	
		
		log.info("{} {}", d, c);
		
		boolean e = a > b && a > c++;
		log.info("{} {}", e, c);
	}

}
