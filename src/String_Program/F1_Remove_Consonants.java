package String_Program;

import java.util.HashMap;
import java.util.Map;

public class F1_Remove_Consonants {
	
	
	
	public static void Remove_Consonants() {

		String name = "great peoples";

		char[] ch = name.toCharArray();

		String rev = "";

		for (char c : ch) {

			if (c== 'A' || c== 'E' || c== 'I' || c == 'O' || c == 'U' || c == 'a' || c == 'e' || c == 'i' || c == 'o'
					|| c == 'u') {

				rev = rev + c;

			}

		}

		System.out.println("-> " + rev);

	} 
	
	
	public static void main(String[] args) {
		
		Remove_Consonants();

	}
}
