package smvita_loops;

import java.util.Scanner;

//Accept a number and a single digit from the user. Then check the number of occurrences of that digit in the number.  
public class Q14sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int num=sc.nextInt();
		System.out.println("ente the digit");
		int count=0;
		int digit=sc.nextInt();
		while(num>0) {
			int remainder=num%10;
			if(remainder==digit) {
				count++;
			}
			num=num/10;
		}
		System.out.println(count);
		
		
		
	}
}
