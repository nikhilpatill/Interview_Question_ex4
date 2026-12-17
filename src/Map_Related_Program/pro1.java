package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class pro1 {

	public static void display() {
		int[] arr = { 5, 2, 3, 6, 8, 3, 2 };
		// output = > Evennumber count 2=1, 6=>1, 8=>1
		int count = 0;

		Map<Integer, Integer> s = new HashMap<Integer, Integer>();

		for (Integer num : arr) {

			if (num % 2 == 0) {

				if (s.containsKey(num)) {
					s.put(num, s.get(num) + 1);

				} else {
					s.put(num, 1);

				}

			}

		}

		for (Map.Entry<Integer, Integer> en : s.entrySet()) {

			if (en.getKey() >= 1) {
				System.out.println(en.getKey() + "=>" + en.getValue());

			}

		}

	}

	public static void odd_num() {

		int[] arr = { 5, 2, 3, 6, 8, 3, 2 };
		// output = > Evennumber count 2=1, 6=>1, 8=>1
		int count = 0;

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int num : arr) {

			if (num % 2 == 1) {

				if (map.containsKey(num)) {
					map.put(num, map.get(num) + 1);
				} else {
					map.put(num, 1);
				}

			}

		}

		for (Map.Entry<Integer, Integer> s : map.entrySet()) {

			System.out.println(s.getKey() + " = " + s.getValue());
		}

	}

	public static void dublicate_charater() {

		String name = "i am not part of gamee";

		char[] ch = name.toCharArray();
		HashMap<Character, Integer> map = new HashMap<Character, Integer>();

		for (char na : ch) {
			if (map.containsKey(na)) {
				map.put(na, map.get(na) + 1);
			} else {

				map.put(na, 1);
			}

		}

		for (Map.Entry<Character, Integer> s : map.entrySet()) {

			if (s.getValue() >= 1) {
				System.out.println(s.getKey() + "=" + s.getValue());
			}

		}

	}

	// count the total number of Array
	public static void main(String[] args) {
		pro1 s = new pro1();
		pro1.dublicate_charater();

	}

}
