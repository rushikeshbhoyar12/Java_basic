package smVitanestedLoops;

import java.util.Scanner;

// Accept a number from the user and print that many prime numbers after the number.    
public class Q7sol {

	public static void main(String[] args) {
		
		Scanner sc =new Scanner(System.in);
		int count=0;
		System.out.println("Enter the number");
		int num=sc.nextInt();
		int n=num;
		while (count < n) {

			num++;
            boolean isPrime = true;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println(num);
                count++;
            }
        }
               


}
}
