package ejercicios.testarrays;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TestArray {

	public static void main(String[] args) {
		int sum = 0;
		int[][] s = new int[2][];

		s[0] = new int[]{1, 1, 2};
		s[1] = new int[]{0, 1}; // o también s[1] = new int[]{1}
		
		for (int[] c : s) {
			for (int n : c) {
				sum += n;
			}
		}
		
		log.info("Suma: {}", sum);
	}

}
