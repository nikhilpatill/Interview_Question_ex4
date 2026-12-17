package String_Program;

public class F1_Reverse_charater_in_String {

	// charater reverse only
	
	
	public static void display() {
		
	String name = "black is cat";
	String rev = "";
	
	String[] ch = name.split(" ");
	
	for(String c : ch) {
		
		for(int i=c.length()-1;i>=0;i--) {
			
			
			rev = rev+c.charAt(i);
		}
		
	}
	
	System.out.println(rev);
	
	}
	
	
	
	public static void show() {
		
		String name  = "balck is cat";
		
		String[] ch = name.split(" ");
		
		String rev = "";
		
		for(String c : ch) {
			
			for(int i=c.length()-1;i>=0;i--) {
				
				rev = rev+c.charAt(i)+" ";
				
			}
			
			
		}
		
		System.out.println(rev);
		
	}
	
	


	public static void main(String[] args) {
		show();
		display();
		
	}

}
