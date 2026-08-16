package array;

public class Multidimensionalarrayexample1 {
	
	    public static void main(String[] args) {
	        int[][] arr = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {3, 4, 6}
	        };

	        int[][] arr1 = {
	            {1, 2, 3},
	            {4, 5, 6},
	            {1, 2, 3} 
	        };
	        System.out.println(arr.length);

	        int[][] result = new int[3][3];

	        for (int i = 0; i < arr.length; i++) {
	            for (int j = 0; j < arr.length; j++) {
	                result[i][j] = 0;
	                for (int k = 0; k < arr.length; k++) {
	                  //  result[i][j] = result[i][j]+(arr[i][k] * arr1[k][j])
	                	//or
	                    result[i][j] += arr[i][k] * arr1[k][j];
	                }
	                System.out.printf("%d \t ", result[i][j]);
	            }
	            System.out.println(); // To move to the next line after each row
	        }
	    }
	}

	