package Map_Related_Program;

import java.util.HashMap;
import java.util.Map;

public class find_evenNumber_1_to_100 {
	
	// {1, 2, 4, 5, 7,....100}   find the even number  1, 100  
	

	public static void  show13() {
		
	      int[] arr = {1, 2, 4, 5, 7};

	        int n = 100;

	        HashMap<Integer, Integer> map = new HashMap<Integer,Integer>();

	      for(int i=1;i<=100;i++) {
	    	  
	    	  map.put(i, 1);
	    	  
	      }
	      
	      System.out.println(map);
	      
	      for(Map.Entry<Integer, Integer> s : map.entrySet()){
	    	  
	    	  if(s.getKey()%2==0) {
	    		  
	    		  System.out.println(s.getKey());
	    	  }
	    	  
	    	  
	      }
	        
	       
	    }

		
	

	
		
	
	public static void main(String[] args) {
		
		show13();
		
		
	} 
		
	
}
