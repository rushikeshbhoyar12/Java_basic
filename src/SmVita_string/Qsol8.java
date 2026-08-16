package SmVita_string;

import java.util.Scanner;

public class Qsol8 {
	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a string:");
	        String str = sc.nextLine();

	        System.out.println("Enter a character to delete:");
	        char ch = sc.next().charAt(0);

	        String result = "";

	        for (int i = 0; i < str.length(); i++) {

	            if (str.charAt(i) != ch) {
	                result = result + str.charAt(i);
	            }
	        }

	        System.out.println("String after deleting " + ch + ": " + result);

	        sc.close();
	    }
	}

