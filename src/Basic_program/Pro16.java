package Basic_program;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Pro16 {

	public void arr_function() {

		int arr[] = { 10, 20, 30, 40, 50, 60 };

		for (int i = 0; i <= arr.length - 1; i++) {

			System.out.println(arr[i]);

		}

		for (int num : arr) {

			System.out.println(num);

		}

	}

	public void arr_list() {

		ArrayList<String> name = new ArrayList<String>();
		name.add("nikhil");
		name.add("patil");
		name.add("vishal");

		System.out.println(name);

		System.out.println(name.get(0));
		System.out.println(name.get(1));
		System.out.println(name.get(2));

		if (name.contains("nikhil")) {

			name.set(0, "ram");
		}
		System.out.println(name);

		System.out.println(name.remove(0));
		System.out.println(name);

	}

	public void mapexample() {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		int arr[] = { 1, 2, 3, 4, 5, 6, 6, 7, 8 };

		for (int num : arr) {

			if (map.containsKey(num)) {
				map.put(num, map.get(num) + 1);
			} else {
				map.put(num, 1);
			}
		}

		for (Map.Entry<Integer, Integer> s1 : map.entrySet()) {

			if (s1.getValue() >= 1) {
				System.out.println(s1.getKey() + "=>" + s1.getValue());
			}
		}

	}

	public void entrySet() {

		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		int[] arr = { 10, 20, 30, 40, 50, 60, 70 };

		for (int s1 : arr) {
			
			for (Map.Entry<Integer, Integer> s : map.entrySet()) {
				System.out.println(s.getKey() + "=" + s.getValue());
				// System.out.println(s.getValue());
			}
		}

	}

	public static void main(String[] args) {

		Pro16 s = new Pro16();

		s.entrySet();

	}
}
