package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class find_dublicate_character_String {
	
public static void display() {
		
		String name  = "i am nikhil i am good boy";
		
		String name1 = name.replaceAll(" ","");
		
		char[] ch = name1.toCharArray();
		
		System.out.println(name1);
		
		Map<Character,Integer> map = new HashMap<Character,Integer>();
		
		for(char ch1 : ch) {
			
			map.put(ch1,map.getOrDefault(ch1,0)+1);
		}
		
		for(Entry<Character, Integer> s: map.entrySet()) {
			
			  if(s.getValue()>1) {
				  
					System.out.println(s);
			  }
			
			
		}
		
	}


public static void main(String[] args) {
	
	  display();
}

  
	
}



