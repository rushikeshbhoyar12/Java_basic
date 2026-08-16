package smVitanestedLoops;
//Print all twin prime numbers between 1 to 20     
public class Q6sol {

	public static void main(String[] args) {


        for (int i = 2; i <= 20; i++) {

            boolean isPrime1 = true;
            boolean isPrime2 = true;

            for (int j = 2; j < i; j++) {
            	
                if (i % j == 0) {
                    isPrime1 = false;
                    break;
                }
            }
            for (int j = 2; j < i+2; j++) {
           	 
               if ((i+2) % j == 0) {
                   isPrime2 = false;
                   break;
               }
           }
            

            if (isPrime1 && isPrime2) {
                System.out.println(i+" "+(i+2));
            }
        }

	}}
