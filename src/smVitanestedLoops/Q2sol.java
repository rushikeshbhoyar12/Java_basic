package smVitanestedLoops;

import java.util.Scanner;

//) Print all Armstrong number between 1 to 200000  
public class Q2sol {

public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter the num");
	
	for (int i = 1; i < 200000; i++) {
		int num = i;
        int count = 0;
        double As = 0;

        // Count digits
        int temp = i;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
		
		while(num>0) {
			int remainder=num%10;
			//System.out.println(remainder);
			double cube=Math.pow(remainder,count);
			
			As= (As+cube);
			
			
			
			num=num/10;
		}
		
		if(i==As) {
			System.out.println(i);
		}
		
	}
	 
}
}
