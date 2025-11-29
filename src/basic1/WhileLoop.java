package basic1;

public class WhileLoop {
	 public static void main(String[] args) {
	
	
 int n=6,j=1,l=1;
 
	 while(j<=n) {
		 while(l<=j){
			 
		 System.out.print("*");
		 l++;
		 }
		
		 System.out.print("\n");
		 j++;
		 l=1;
	 }
 System.out.println("-----");
	  
	 int p=0,r=5,m=0;
	
	 while(m<r) {
		 
	 while(p<=m) {
		 System.out.print("*");
		 p++;
	 }
	 System.out.print('\n');
	 m++;
	 p=0;
	 }
	 }
}
