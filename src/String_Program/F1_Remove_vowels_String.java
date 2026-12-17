package String_Program;

import java.util.HashMap;
import java.util.Map;

public class F1_Remove_vowels_String {
	
	
	public static void Remove_the_vowels() {

		String name = "Great Responsibilities";

		char[] ch = name.toCharArray();

		String rev = "";

		for (char c : ch) {

			if (c!= 'A' && c != 'E' && c != 'I' && c != 'O' && c != 'U' && c != 'a' && c != 'e' && c != 'i' && c != 'o'
					&& c != 'u') {

				rev = rev + c;

			}

		}

		System.out.println("remove vowels => " + rev);

	} 
	
	
	public static void main(String[] args) {
		
		Remove_the_vowels();
		
		String name = "Great Responsibilities";

		String name1 = name.replaceAll("[aeiouAEIOU]", "") ;
		
		System.out.println(name1);

	}
	

}
