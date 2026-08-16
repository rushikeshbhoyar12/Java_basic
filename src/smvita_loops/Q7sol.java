package smvita_loops;

import java.util.Scanner;

public class Q7sol {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the num");
		int n=sc.nextInt();
		int a=n;
		
		 double As=0;
		while(n>0) {
			int remainder=n%10;
			//System.out.println(remainder);
			double 			cube=Math.pow(remainder,3);
			
			As= (As+cube);
			
			
			
			n=n/10;
		}
		System.out.println(As);
		
		if(a==As) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
		
	}
}
