import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestCompilationRecord {
	
	// A - No compila. No puede haber miembros dentro de un record
	//record Point(int x, int y) {
	//    private int z;
	//}
	
	// B - Compila. Se permiten variables estáticas y métodos calculados
	record Point(int x, int y) {
	    static int counter;
	    int sum() { return x + y; }
	}
	
	// C - No compila. No puede extender de Object 
	// record Point(int x, int y) extends Object {}
	
	// D - No compila. Debe ser public, private, protected, static, final o strictfp
	//abstract record Point(int x, int y) {}

	public static void main(String[] args) {
		var p1 = new Point(1, 2);
		var p2 = new Point(1, 2);
		
		log.info("{}", p1 == p2);
		log.info("{}", p1.equals(p2));
		log.info("{}", p1.x());
	}

}
