package Map_Related_Program;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Program7 {
	
	
	public static void dis()
	{
		
		String name ="google";
		
		char[] ch = name.toCharArray();
		
		HashSet<Character> s = new HashSet<Character>();
		
		for(char c : ch)
		{
			s.add(c);
						
		}
		
		
		System.out.println(s);
		
	}
	
	
	
	
	

	public static void main(String[] args) {
		
		
		dis();
		
		String name ="google";
		
		char[] ch = name.toCharArray();
		
		Set<Character> s =new HashSet<Character>();
		
		
		
		for(char c : ch)
		{
		    s.add(c);
			
		}
		
	    System.out.println(s);
}

}
