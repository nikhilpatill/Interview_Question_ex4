package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class first_highest_frequncy_element3 {
	
	

	public static void  show13() {
		
		int[]arr = {10,20,30,40,50,50,50,50,60};
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i : arr) {
			
			map.put(i, map.getOrDefault(i,0)+1);
			
		}
		int maxfrequency = 0;
		int element =0;
		
		for(Map.Entry<Integer, Integer> s: map.entrySet()) {
			
			if(s.getValue()>maxfrequency) {
				
				maxfrequency = s.getValue();
				element  = s.getKey();
			}
		}
		
		System.out.println("high frequncy element =>" +maxfrequency);
		System.out.println("element =>"+ element);
		
		
	}

	public static void show() {
		

		int[] arr = { 10,10, 20,20,20, 30, 40, 50, 60 };

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();

		for(int i : arr) {
			
			map.put(i, map.getOrDefault(i, 0)+1);
			
		}
		
		int maxcount =0;
		int maxelement =0;
		
		for(Map.Entry<Integer, Integer> s: map.entrySet()) {
			
			if(s.getValue()>maxcount) {
				
				maxcount =   s.getValue();
				maxelement = s.getKey();
				
				
			}
			
		}
		
		System.out.println("high frequncy element -> "+ maxelement);
		System.out.println("high frequncy -> "+ maxcount);
		
		
	}

	public static void main(String[] args) {
		
		show13();
		show();
		
        int[] arr = {1, 2, 4, 5, 6};

        int n = 6;

        HashMap<Integer, Integer> map = new HashMap<Integer,Integer>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int i = 1; i <= n; i++) {

            if (map.getOrDefault(i, 0) == 0) {
                System.out.println("Missing number: " + i);
            }
        }
    }

		
	
}
