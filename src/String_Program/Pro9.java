package String_Program;

public class Pro9 {

	// palidrom String mom thsis palidrom
	
	
	public static void show() {
		
		String name = "nikhil";
		
		String rev="";
		
		for(int i=name.length()-1;i>0;i--) {
			
			rev= rev+name;
			
			
		}
		
		if(rev.equalsIgnoreCase(name))
		{
			System.out.println("this is the palidropm" + rev);
		}
		else {
			
			System.out.println("this is not palidropm" + rev);
		}
		
		
		
		
	}

	public static void dis() {

		String name = "nikhil";

		String rev = "";

		for (int i = name.length() - 1; i > 0; i--) {

			rev = rev + name;

		}

		if (rev.equalsIgnoreCase(name)) {

			System.out.println("this is palifrom name");
		} else {

			System.out.println("this is not palidrom");
		}

	}

	public static void main(String[] args) {
		show();
		dis();
		String name = "nikhil";

		String rev = "";

		for (int i = name.length() - 1; i > 0; i--) {

			rev = rev + name;

		}

		if (rev.equalsIgnoreCase(name)) {
			System.out.println("this is the palidrom");
		} else {
			System.out.println("this is not palidrom");
		}

	}

}
