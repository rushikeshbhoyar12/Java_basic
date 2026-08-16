package SmVita_string;

import java.util.Scanner;

//Accept a string from the user, accept a character from the user and count the occurrence of the same. 
public class Q1sol {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == ch) {
                count++;
            }
        }

        System.out.println("Occurrence of " + ch + " = " + count);

        sc.close();
    }
}
