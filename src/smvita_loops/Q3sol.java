package smvita_loops;

import java.util.Iterator;
import java.util.Scanner;

public class Q3sol {

	public static void main(String[] args) {
//		qsol3
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter 10 nos");
//		int positive=0;
//		int negative=0;
//		int zero=0;
//		for(int i=0;i<=10;i++) {
//			int m= sc.nextInt();
//			if(m>0) {
//				positive++;
//			}
//			else if(m<0) {
//				negative++;
//			}
//			else {
//				zero++;
//			}
//			
//		}
//		System.out.println("positive are :- "+positive);
//		System.out.println("negative are :- "+negative);
//		System.out.println("Zero are :- "+zero);

		
//		qsol4
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter the no");
//		int sum =0;
//		int digits=sc.nextInt();
//		
//		while(digits>0) {
//			int remainder=digits%10;
//			sum=sum+remainder;
//			digits=digits/10;
//		}
//		System.out.println(sum);
	
//		qsol5		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the no");
		int digits=sc.nextInt();
		int reverse=0;
		while(digits>0) {
			int remainder=digits%10;
			 reverse=(reverse*10)+remainder;
			 digits=digits/10;
		}
		System.out.println(reverse);
		
		
	}

}
