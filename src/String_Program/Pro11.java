package String_Program;

public class Pro11 {
	
	public static void aim() {
		
		String name = "this is the game of the comman man ";
		
		
		String str1 = name.replaceAll("//s", "");
		
		System.out.println(str1);
	}

	// remove the space in between charater 
	public static void main(String[] args) {

		String name = "nikhil patil ganesh aihi";
	
		System.out.println(name);
		String newnm = name.replaceAll("\\s", "");
		
		System.out.println(newnm);
	}
	
}
