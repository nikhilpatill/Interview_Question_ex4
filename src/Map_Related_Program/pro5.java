package Map_Related_Program;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class pro5 {

	  // second largest elements
    static void print2largest(Integer arr[])
    {
        // Sort the array in descending order
        Arrays.sort(arr,Collections.reverseOrder());
        for(int i=0;i<arr.length-1;i++)
        {
        	 System.out.println("second largerst elements =>"+arr[1]);
        	 break;
        }
       
        
        
        
    }
    
    public static void display(Integer[] arr) {
    	
    	Arrays.sort(arr,Collections.reverseOrder());
    	
    	for(int i=0;i<=arr.length-1;i++)
    	{
    		
    		System.out.println(arr[i]);
    		
    		
    	}
    }

    // Driver code
    public static void main(String[] args)
    {
        Integer arr[] = {12, 35, 1, 10, 34, 1 };
        int n = arr.length;
        display(arr);
        print2largest(arr);
    }



}
