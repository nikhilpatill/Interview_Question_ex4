package String_Program;

import java.util.HashMap;
import java.util.Map;

public class F1_Reverse_words_in_String {
	
	
	
	public static void Remove_Consonants() {

		String name = "cat is black";

		String[] n = name.split(" ");
		
		String rev = " ";
		
		for(int i=n.length-1;i>=0;i--) {
			
		    rev = rev+n[i] + " ";
			
		}
		
		
		System.out.println(rev);

		

	} 
	
	
	public static void main(String[] args) {
		
		Remove_Consonants();

	}
}
