package Map_Related_Program;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class first_repeated_element2 {
	
	
	public static void show10() {
		
		int[] arr= {10,20,30,40,40,50,50};
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i : arr) {
			
			map.put(i,map.getOrDefault(i,0)+1);
			
		}
		
		for(int i : arr) {
			
			if(map.get(i)>1) {
				
				System.out.println("this is first repeinting charter"+ i);
				break;
			}
		}
		
		
	}

	public static void show() {

		int[] arr = { 20, 30, 10, 10, 30, 40, 50, 60 };

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int i : arr) {

			 map.put(i, map.getOrDefault(i, 0) + 1);

		}
		
		for(int i : arr) {
			
			if(map.get(i)>1) {
				
				System.out.println("this is first reping charter ->"+ i);
				break;
				
			}
		}

	}

	public static void main(String[] args) {
		show10();
		show();
		
		

	}

}
