package SmVita_string;

import java.util.Scanner;
import java.util.Arrays;
public class Q6sol {

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        String[] names = new String[5];

		        // Accept 5 names
		        System.out.println("Enter 5 names:");

		        for (int i = 0; i < names.length; i++) {
		            names[i] = sc.nextLine();
		        }

		        // Sort names in ascending order
		        Arrays.sort(names);

		        System.out.println("Names in ascending order:");

		        for (int i = 0; i < names.length; i++) {
		            System.out.println(names[i]);
		        }

		        // Accept name to search
		        System.out.println("Enter name to search:");
		        String search = sc.nextLine();

		        boolean found = false;

		        for (int i = 0; i < names.length; i++) {

		            if (names[i].equals(search)) {
		                found = true;
		                break;
		            }
		        }

		        if (found) {
		            System.out.println("Name is present in the array.");
		        } else {
		            System.out.println("Name is not present in the array.");
		        }

		        sc.close();
		    }
		

	}


