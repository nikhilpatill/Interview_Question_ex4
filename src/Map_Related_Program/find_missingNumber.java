package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class find_missingNumber {
	
	
	public static void  show14() {
		
	      int[] arr = {1, 2, 4, 5};

	        int n = 5;

	        HashMap<Integer, Integer> map = new HashMap<Integer,Integer>();

	        for (int num : arr) {
	            map.put(num, map.getOrDefault(num, 0) + 1);
	        }

	        for (int i = 1; i <= n; i++) {

	            if (map.getOrDefault(i, 0)==0) {
	                System.out.println("Missing number: " + i);
	                
	            }
	        }
	        
	       
	    }

	
	

	public static void  show13() {
		
	      int[] arr = {1, 2, 4, 5};

	        int n = 5;

	        HashMap<Integer, Integer> map = new HashMap<Integer,Integer>();

	        for (int num : arr) {
	            map.put(num, map.getOrDefault(num, 0) + 1);
	        }

	        for (int i = 1; i <= n; i++) {

	            if (map.getOrDefault(i, 0) == 0) {
	                System.out.println("Missing number: " + i);
	                
	            }
	        }
	        
	       
	    }

		
	

	
		
	
	public static void main(String[] args) {
		
		show14();
		show13();
		
		
	} 
		
	
}
