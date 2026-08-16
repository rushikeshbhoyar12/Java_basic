package SmVita_string;

import java.util.Scanner;

public class Q3sol {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Enter a sentence:");
	        String str = sc.nextLine();

	        int count = 0;

	        for (int i = 0; i < str.length(); i++) {

	            if (str.charAt(i) == ' ') {
	                count++;
	            }
	        }

	        // Number of words = number of spaces + 1
	        count++;

	        System.out.println("Number of words = " + count);

	        sc.close();
	    }
	}


