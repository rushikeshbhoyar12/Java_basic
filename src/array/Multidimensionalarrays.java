package array;

public class Multidimensionalarrays {
public static void main(String[] args) {
	
	int [][]arr= new int[1][2];
	arr[0][0]=120;
	
	arr[0][1]=199;
	System.out.println(arr[0][1]);
	
	System.out.println("------");
	
	
	int [][]flat= new int[2][2];
	flat [0][0]=202;
    flat [0][1]=230;
   
	flat [1][0]=363;
    flat [1][1]=223;

  //System.out.println(flat[0].length);
    for(int i=0;i<flat.length;i++) {
    	//System.out.println(flat.length);
    	for(int j=0;j<flat[i].length;j++) {
    		System.out.print(flat[i][j] + " ");

    	}
    	System.out.print("\n");
   }
	
	}
}

