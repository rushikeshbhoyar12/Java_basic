package smVitanestedLoops;



//Q.1) Print all special numbers between 1 to 200000  
public class Q1sol {

	public static void main(String[] args) {
	
		
	
		 
		 for (int i = 1; i <= 200000; i++) {
			 int k=i;
			 int sp=0;
			 while(k>0) {
					int remainder=k%10;
					//System.out.println(remainder);
					 int fact=1;
					for (int j = remainder; j > 0; j--) {
						fact=fact*j;
						
					}
					//System.out.println(fact);
					sp=sp+fact;
					k=k/10;
				}
				if(i==sp) {
					System.out.println(i);
				}
				
		}
		
	
	}

}
