package smvita_loops;

import java.util.Scanner;

public class Q4sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter numbers");
		int n=sc.nextInt();
		int digits=n;
		int reverse=0;
		while(digits>0) {
			int remainder=digits%10;
			 reverse=(reverse*10)+remainder;
			 digits=digits/10;
		}
		System.out.println(reverse);
		if(n==reverse) {
			System.out.println("is  palindrome");
		}
		else {
			System.out.println("not a palindrome");
		}
		

	}

}
