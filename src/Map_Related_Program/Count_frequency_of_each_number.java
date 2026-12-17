package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Count_frequency_of_each_number {
	
	public static void Count_frequency_each_character() {
		
		String name  = "i am nikhil i am good boy";
		 
		String name1 = name.replaceAll("//s", "");
		
		Map<Character,Integer> map = new HashMap<Character,Integer>();
		
		for(char ch : name1.toCharArray()) {
			
			map.put(ch,map.getOrDefault(ch,0)+1);
		}
		
		for(Entry<Character, Integer> s: map.entrySet()) {
			
			if(s.getValue()==2)
			{
				System.out.println("display only two count charter "+s);
			}
			
				
			
		}
		
	}
	
	public static void display() {
		
		int[] arr = {10,20,30,40,50,50,40,30,20};
		
		Map<Integer,Integer> map = new HashMap<Integer,Integer>();
		
		for(int i : arr) {
			
			
			map.put(i,map.getOrDefault(i,0)+1);
		}
		
		for(Map.Entry<Integer, Integer> s: map.entrySet()) {
			
			
				System.out.println(s);
			
		}
		
		
	}
	
	public static void main(String[] args) {
		Count_frequency_each_character();
		display();
		
	}

}
