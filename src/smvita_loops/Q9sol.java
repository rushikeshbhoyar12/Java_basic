package smvita_loops;
// Accept a number from the user and print the next 5 numbers.

import java.util.Scanner;

public class Q9sol {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int n=sc.nextInt();
		for (int i = 0; i < 5; i++) {
			n=n+1;
			System.out.println(n);
		}
	}
}
