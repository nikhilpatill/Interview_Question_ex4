package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class first_non_repeated_element {
	
	public static void show() {
		
		int[] arr = {10,20,30,30,40,40,50,60};
		
		Map<Integer , Integer> map = new HashMap<Integer,Integer>();
		
		for(int i : arr) {
			
			if(map.containsKey(i)) {
				
				map.put(i, map.get(i)+1);
			}
			else {
				
				map.put(i,1);
			}
			
		}
		
		for(int i : arr) {
			
			if(map.get(i)==1) {
				
				System.out.println(i);
				break;
			}
		}
		
	}

	// dublicate elemets in array
	
	public static void display1() {

		String name  = "nikhil";

		   char[] ch = name.toCharArray();
		Map<Character, Integer> map = new HashMap<Character, Integer>();

		for (char i : ch) {

			
           map.put(i,map.getOrDefault(i,0)+1);


		}
		
		for(char i : ch) {
			
			if(map.get(i)==1) {
				
				
					 System.out.println("First non repeting-repeated element: " + i);
					break;
	 
				
			}
			
		}
		

	}

	public static void display() {

		int[] arr = { 10, 20, 30, 40, 50, 50, 60, 60 };

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int i : arr) {

			

				map.put(i, map.getOrDefault(i,0) + 1);


		}
		
		for(int i : arr) {
			
			if(map.getOrDefault(i, 0)==1) {
				
				
					 System.out.println("First non repeting-repeated element: " + i);
					break;
	 
				
			}
			
		}
		

	}
	
	
	public static void reverse_String() {
	
	{

        String str = "google";

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {

            rev = rev + str.charAt(i);

        }

        System.out.println(rev);
    }
	}
	

	public static void main(String[] args) {
		display1();
		display();
		reverse_String();
		
	}
	
}
