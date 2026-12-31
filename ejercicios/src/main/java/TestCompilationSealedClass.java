import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestCompilationSealedClass {
	
	// A - Compila. Shape permite Circle y Square
	sealed class Shape permits Circle, Square {}
	final class Circle extends Shape {}
	final class Square extends Shape {}
	
	// B - No compila. Circle no existe, y Shape no está permitida
	//sealed class Shape permits Circle {}
	//final class Square extends Shape {}
	
	// C - Compila. Circle extiende directamente de Shape, y Shape permite que la extienda cualquiera
	//sealed class Shape {}
	//final class Circle extends Shape {}
	
	// D - No compila. Circle es una clase interna de Shape
	//sealed class Shape permits Circle {
	//    final class Circle extends Shape {}
	//}
	
	public static void main(String[] args) {
		
	}
}
