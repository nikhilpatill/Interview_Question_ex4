package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Count_pairs_given_array {
	

	
	public static void display() {
		
		int[] arr = {10,20,30,40,50,50,40,30,20};
		int n=50;
		
		Map<Integer,Integer> map = new HashMap<Integer,Integer>();
		int count = 0;
		
		for(int i : arr) {
			
			
			map.put(i,map.getOrDefault(i,0)+1);
		}
		
		for(int i=0;i<=n-1;i++) {
			
			if(map.getOrDefault(i, 0)==2) {
				
				count++;
				System.out.println(i + " ==> " +map.get(i));
				
			}
		}
		
		System.out.println("pair of element in array --> "+count);
		
	}
	
	public static void main(String[] args) {
		//Count_frequency_each_character();
		display();
		
	}

}
