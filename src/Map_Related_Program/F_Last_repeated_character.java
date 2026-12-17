package Map_Related_Program;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class F_Last_repeated_character {
	
	
	public static void show10() {
		
		String name = " this is the game of power";
		
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		char[] ch = name.toCharArray();
		for(char i : ch) {
			
			map.put(i,map.getOrDefault(i,0)+1);
			
		}
		
         for(int i = name.length()-1 ; i>0 ; i--) {
        	 
        		  char c = name.charAt(i);
        		  
        		  
        		  if(map.get(c)>1) {
        			  
        			  System.out.println(c);
        			  break;
        		  }
        	   }
        	 			
		}
		
		
	
		
	


	public static void main(String[] args) {
		show10();
		
		
		

	}

}
