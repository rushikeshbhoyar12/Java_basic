package smvita_loops;

import java.util.Scanner;
//Go on accepting numbers from the user till the user enters 0 and calculate the sum of these numbers.    
public class Q8sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int n=sc.nextInt();
		int sum=0;
		while(n!=0) {
			n=sc.nextInt();
			sum=sum+n;
		}
		System.out.println(sum);
	
	}
}
