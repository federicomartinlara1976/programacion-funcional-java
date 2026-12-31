import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestPrecedencia {

	static int i;
	
	public static void main(String[] args) {
		int a = 2, b = i + 1;
		
		if ((a++ > ++b) && (++a > 5)) {
			a += b;
		}
	}

}
