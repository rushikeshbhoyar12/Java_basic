package SmVita_string;

import java.util.Scanner;

public class Q2sol {

	
		public static Boolean pal(String a) {
			
			for(int i=0;i<a.length()/2;i++) {
				if(a.charAt(i)!=a.charAt(a.length()-1-i)) {
					return false;
				}
			}
			return true;//it will return true after whole string is checked means loops is run and there is no a singl;e mismatch then the string is not palidrome
			
			
		}
		
		
		
		
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a string:");
	        String str = sc.nextLine();
	        	
	        	System.out.println(pal(str));
	        	
		}

	

}
