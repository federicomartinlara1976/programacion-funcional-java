
public class TestCompilationRecord {
	
	// A - No compila. No puede haber miembros dentro de un record
	//record PointA(int x, int y) {
	//    private int z;
	//}
	
	// B - Compila. Se permiten variables estáticas y métodos calculados
	record PointB(int x, int y) {
	    static int counter;
	    int sum() { return x + y; }
	}
	
	// C - No compila. No puede extender de Object 
	// record PointC(int x, int y) extends Object {}
	
	// D - No compila. Debe ser public, private, protected, static, final o strictfp
	//abstract record PointD(int x, int y) {}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
