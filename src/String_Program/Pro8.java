package String_Program;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Pro8 {

	// Remove the digit dublicate 
	public static void main(String[] args) {

	
		String name = "google";
		
		Set<Character> s = new HashSet();
		
		for(char c : name.toCharArray()) {
			
			s.add(c);
		}
		
		
		System.out.println(s);
		
		
	}
}
