package smvita_loops;

import java.util.Scanner;

// Accept a number from the user and print those many numbers after the number. 
public class Q10sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int num=sc.nextInt();
		
System.out.println("enter the range of num you want to print till");		
int numafterit=sc.nextInt();


for (int i = 1; i <= numafterit; i++) {
	num=num+1;
	System.out.println(num);
	
	
}

	}
}
