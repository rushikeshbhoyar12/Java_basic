package basic1;

public class Dowhile {
	  public static void main(String[] args) {
	        int i = 0;
	        do {
	            System.out.println(i);
	            i++;
	        } while (i<9);
	       
	        System.out.println("kbei");
	  
	  
	  int o=5,j=1,l=1;
		  
      do {
		  do {
			  System.out.print("*"); 
			  l++;
		  }while(j>=l);
		  System.out.print("\n");
		j++;
		l=1;
	   
	  }while(j<=o);
      
      
      System.out.println("-------");
      int p=0,y=5,m=0;
      do {
		  do {
			  System.out.print("*"); 
			 m++;
		  }while(y>=m);
		  System.out.print("\n");
		y--;
	   m=0; 
	  }while(p<=y);
}
}