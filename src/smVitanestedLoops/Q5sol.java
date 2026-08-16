package smVitanestedLoops;

import java.util.Iterator;
import java.util.Scanner;
//Q.5) Print all prime number between 51 to 100  
public class Q5sol {

	public static void main(String[] args) {


        for (int i = 51; i <= 100; i++) {

            boolean isPrime = true;

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime == true) {
                System.out.println(i);
            }
        }
		
		

		
		

	}

}
