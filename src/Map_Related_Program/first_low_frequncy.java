package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class first_low_frequncy {
public static void  show13() {
		
		int[]arr = {10,20,30,40,50,50,50,50,60};
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i : arr) {
			
			map.put(i, map.getOrDefault(i,0)+1);
		}
		
		int minCount = Integer.MAX_VALUE;
		
		System.out.println(minCount);
		
	      for (int count : map.values()) {
	    	  
	    	  if(count < minCount) {
	    		  
	    		  minCount = count;
	    	  }
		}
		
		for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
			
			  if (entry.getValue() == minCount) {
	                System.out.println("Element = " + entry.getKey());
	                System.out.println("Frequency = " + entry.getValue());
	         }
		
		}
		
		
		
	}

   public static void main(String[] args) {
	
	show13();
	
}

}
