package ejercicios.interfaces;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Prueba2 {

	public static void main(String[] args) {
		Test2 test2 = new Test2();
		test2.m();
		
		InterfazA interfazA = new Test2();
		interfazA.m();
		
		InterfazB interfazB = new Test2();
		interfazB.m();
	}

}
