package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class pro3 {
	
	
	public static void show3() {
		
		String name = "this is your name please conform";
		
		char[] ch = name.toCharArray();
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(char c :ch) {
			
			
			if(map.containsKey(c)) {
				
				map.put(c, map.get(c)+1);
				
			}
			else {
				
				map.put(c, 1);
			}
			
		}
		
		
		
		for(Map.Entry<Character, Integer> s: map.entrySet() ) {
			
			System.out.println(s.getKey() + "==>" + s.getValue());
			
			
			
		}
		
	}
	
	
	public static void show() {
		
		
		int[] arr = {5,10,29,30,30,30,45};
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i: arr) {
			
			if(i%2==0) {
				
				if(map.containsKey(i)) {
					
					map.put(i, map.get(i)+1);
					
				}
				else {
					
					map.put(i, 1);
				}
				
				
				
			}
			
		}
		
		for(Map.Entry<Integer, Integer> s : map.entrySet()) {
			
			System.out.println("even number frequency count "+s.getKey() + "-->" + s.getValue());
			
		}
		
		
		
	}

	public static void display() {
		int[] arr = { 5, 2, 3, 6, 8, 3, 2 };
		// output = > odd number dublicate count count 2=1, 6=>1, 8=>1

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int a : arr) {

			if (a % 2 == 1) {

				if (map.containsKey(a)) {
					map.put(a, map.get(a) + 1);

				} else {
					map.put(a, 1);
				}

			}

		}

		for (Map.Entry<Integer, Integer> s : map.entrySet()) {

			if (s.getValue() >= 1) {

				System.out.println(s.getKey() + "=>" + s.getValue());
			}

		}

	}

	// count the total number of Array
	public static void main(String[] args) {
		// Evennumber();
		show3();
		display();
		show();
	}

}
