package basic1;

import java.util.Scanner;

public class StringExample {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter your name");
		String i=sc.next();		
		System.out.println(i.length());
		System.out.println(i.endsWith("u"));
		System.out.println(i);
		}

}
