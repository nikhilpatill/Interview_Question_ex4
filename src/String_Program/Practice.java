package String_Program;

import java.util.HashMap;
import java.util.Map;

public class Practice {

//	aeiou => count   Nikhil 
	
	
	public static void displayed() {
		
		String name = "i am nikhil ganesh patil";
		
		char[] ch = name.toCharArray();
		
		   Map<Character, Integer> map = new HashMap<Character, Integer>();
		   
		   for(char c : ch) {
			   
				if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
				 
					if(map.containsKey(c)) {
						
						map.put(c, map.get(c)+1);
					}
					else {
						
						map.put(c, 1);
					}
				   
			   }
			   
			   
			   
		   }
		   
		   for(Map.Entry<Character, Integer> s : map.entrySet()) {
			   
			   
			   System.out.println(s.getKey() + "==>" + s.getValue());
			   
			   
		   }
		
		
		
		
	}
	
	

	public static void main(String[] args) {
		displayed();

		String name = "nikhil";

		int count = 0;

		char[] ch = name.toCharArray();

		for (int i = 0; i < +ch.length - 1; i++) {

			if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u')

			{

				count++;

			}

		}

		System.out.println("count of " + count);

	}

}
