package String_Program;

import java.util.HashMap;
import java.util.Map;

public class F1_tranform_String_givan_output {
	
	//String name = "cat is black";
	//output  = cat-is-black
	
	public static void Remove_Consonants() {

		String name = "cat is black";

		String[] n = name.split(" ");
		
		String rev = " ";
		
		for(String str: n) {
			
			
				
				rev = rev + str + "-";
				
				
				
		}
		
		System.out.println(rev);

		

	} 
	
	
	public static void main(String[] args) {
		
		Remove_Consonants();

	}
}
