import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestIgualdadObjetos {
	
	public static void main(String[] args) {
		var n1 = new String("cadena");
		var n2 = new String("cadena");
		
		// Los compara por las referencias de las variables
		if (n1 == n2) {
			log.info("n1 es igual a n2");
		}
		
		// Los compara por el contenido de las variables
		if (n1.equals(n2)) {
			log.info("El contenido de n1 es igual al contenido de n2");
		}
		
		var n3 = "cadena";
		var n4 = "cadena";
		
		// Si lo asignamos sin new sí son iguales, porque las dos apuntan a la misma cadena en el pool de cadenas
		if (n3 == n4) {
			log.info("n3 es igual a n4");
		}
		
		// Con enteros es lo mismo
		Integer int1 = new Integer(20);
		Integer int2 = new Integer(20);
		
		// Los compara por las referencias de las variables
		if (int1 == int2) {
			log.info("int1 es igual a int2");
		}
		
		// Los compara por el contenido de las variables
		if (int1.equals(int2)) {
			log.info("El contenido de int1 es igual al contenido de int2");
		}
		
		var int3 = 20;
		var int4 = 20;
		
		// Si lo asignamos sin new sí son iguales, porque las dos apuntan al mismo número en el pool de números
		if (int3 == int4) {
			log.info("int3 es igual a int4");
		}
		
		n1 = "cadena";
		n2 = "completa";
		
		// Se crea un nuevo objeto n1 y se desreferencia el anterior, que contenía "cadena"
		n1 = n1 + n2;
		log.info("{}", n1);
	}
}
