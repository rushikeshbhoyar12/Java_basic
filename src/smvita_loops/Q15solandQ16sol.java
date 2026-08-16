package smvita_loops;
//Accept 10 numbers from the user and print the highest number.    
//Accept 10 numbers from the user and print the highest number.    

import java.util.Scanner;

public class Q15solandQ16sol {

public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	int max=Integer.MIN_VALUE
			;
	int min=Integer.MAX_VALUE;
	for (int i = 0; i < 10; i++) {
		int  num=sc.nextInt();
		if(max<num) {
			max=num;
		}
		if(min>num) {
			min=num;
		}
	}
	System.out.println(max);
	System.out.println(min);
}
}
