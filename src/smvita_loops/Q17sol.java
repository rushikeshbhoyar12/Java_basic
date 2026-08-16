package smvita_loops;

import java.util.Scanner;

// Accept 10 numbers from the user and print the highest and the 2nd highest number.  
public class Q17sol {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int max=Integer.MIN_VALUE
			;
	int secondmax=0;
	for (int i = 0; i < 10; i++) {
		int  num=sc.nextInt();
		if(max<num) {
			secondmax=max;
			max=num;
		}
		
	}
	System.out.println(secondmax);
	System.out.println(max);
	
}
}
