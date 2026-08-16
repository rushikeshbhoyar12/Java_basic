package basic1;

import java.util.Iterator;

public class Example1 {
	public static void main(String[] args )
	{	int l=5;
		for(int i=1;i<l;i++) {
			for(int k=0;k<i;k++) {
				System.out.print("*");	
			}
			System.out.print("\n");
		}
		int n=5;
		for(int m=n;m>0;m--) {
			for(int b=0;b<m;b++) {
				System.out.print("*");
			}
			System.out.print("\n");
		}
		
		
		System.out.println("====");
		 int m=6;
		for(int i=0;i<=m;i++) {
			for (int j = 0; j < i; j++) {
				System.out.print("*");
			}
			System.out.print("\n");
		}
		
		

	}

}
