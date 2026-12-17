package Map_Related_Program;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeSet;

public class F_remove_dublicte_character {
	
	
    public static void show101()
    {
		String name = "google";
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		char[] ch = name.toCharArray();
		for(char i : ch) {
			
			map.put(i,map.getOrDefault(i,0)+1);
			
		}
		
		for(char i : ch) {
			
			if(map.get(i)==1) {
				
				map.put(i, 1);
			}
			
		}
        
		
       // Set<Character> s = new HashSet<Character>(map.keySet()) ;
        
       System.out.println(map);
         
        		
		}
		
		
	
	
	public static void show10() {
		
		String name = "google";
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		char[] ch = name.toCharArray();
		for(char i : ch) {
			
			map.put(i,map.getOrDefault(i,0)+1);
			
		}
		
        
        Set<Character> s = new HashSet<Character>(map.keySet()) ;
        
        System.out.println(s);
         
        		
		}
		
		
	
		
	


	public static void main(String[] args) {
		show10();
		
		
		

	}

}
