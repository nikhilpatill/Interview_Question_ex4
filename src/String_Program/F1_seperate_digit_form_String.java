package String_Program;

import java.util.HashMap;
import java.util.Map;

public class F1_seperate_digit_form_String {
	
	public static void seperate_digit() {
		
		String name = "Gre13at Respon123sibilities";
		
		char[] ch = name.toCharArray();
		
		for(char c : ch) {
			
			if(c=='1'|| c=='2'|| c=='3'|| c=='4'|| c=='5'|| c=='6'){
				
				System.out.print(c);
					
			}
			
		}
		
		
		
	}

	

	public static void main(String[] args) {

		seperate_digit();
		
		System.out.println("-----------------");

		String name = "Gre13at Respon123sibilities";

		String name1 = name.replaceAll("[^0-9]", "");

		System.out.println(name1);

	}

}
