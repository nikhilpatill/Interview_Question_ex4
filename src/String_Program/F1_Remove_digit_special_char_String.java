package String_Program;

import java.util.HashMap;
import java.util.Map;

public class F1_Remove_digit_special_char_String {
	
	
	public static void Remove_the_digit_special_char() {

		String name = "Great Resp!!@#$%^&*(onsib11234567890ilities";

		char[] ch = name.toCharArray();

		String rev = "";

		for (char c : ch) {

			if (c!= '1' && c != '2' && c != '3' && c != '4' && c != '5' && c != '6' && c != '7' && c != '8' && c != '8'
					&& c != '9'&& c!='!'&& c != '@'&& c!='#'&& c != '$'&& c!='%'&& c != '^'&& c!='&'&& c != '*'&& c!='('&&c!='0') {

				rev = rev + c;

			}

		}

		System.out.println("remove vowels => " + rev);

	} 
	
	
	public static void main(String[] args) {
		
		Remove_the_digit_special_char();
		
		

	}
	

}
