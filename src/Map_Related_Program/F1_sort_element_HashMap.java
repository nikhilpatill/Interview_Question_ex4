package Map_Related_Program;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class F1_sort_element_HashMap {
	
	
	public static void show10() {
		
		

        int[] arr = {10, 40, 50, 30, 20, 60, 100};

      
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		
		for(int i : arr) {
			
			map.put(i,map.getOrDefault(i,0)+1);
			
		}
		
             List<Integer> s = new ArrayList<Integer>(map.keySet());
             
             Collections.sort(s);
             
             System.out.println("sort the element"+s);
        	 			
		}
		
		
	
public static void sort_element_decending_order() {
		
		

        int[] arr = {5,9,2,8,7,6,1,4,3};

      
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		
		for(int i : arr) {
			
			map.put(i,map.getOrDefault(i,0)+1);
			
		}
		
             List<Integer> s = new ArrayList<Integer>(map.keySet());
             
             
             Collections.sort(s, Collections.reverseOrder());
                        	 
            	 System.out.println("sort the element decending order"+s);
            	
             
             
            
        	 			
		}
		
		
	
		
	


	public static void main(String[] args) {
		show10();
		sort_element_decending_order();
		
		

	}

}
