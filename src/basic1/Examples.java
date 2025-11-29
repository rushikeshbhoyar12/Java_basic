package basic1;

import java.util.Scanner;

public class Examples {
	public static void main(String[] args) {
		int n=4;
		
		for(int i=n; i>0;i-- ) {
			for(int j =0;j<i;j++){
				System.out.print("*");
			}
			System.out.print("\n");
			
		}
		System.out.println("----");
		int l=5;
		for(int k=0;k<l;k++) {
			for(int b=-1;b<k;b++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		System.out.println("-----");
		int sum=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		System.out.println("----");
		int o=sc.nextInt();
		for(int w=0;w<o;w++) {
			sum=sum+w;
			System.out.println(sum);
		}
		int mul=1;
		System.out.println("-----");
		for(int e=1;e<o;e++) {
			mul=e*o;
			System.out.println(mul);
			
		}
	}
   
}
