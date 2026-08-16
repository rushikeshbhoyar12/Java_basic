package array;

public class Jagged_array {
	
		public static void main(String[] args) 
		{
			int nums[][]=new int [3][]; //jagged
//			A jagged array is a 2D array where each row can have a different number of columns.
			nums[0]=new int [3];
			nums[1]=new int [4];
			nums[2]=new int [2];
			
//			int nums[][]=new int [3][4];
//			int nums[][]=new int [3][4][5]; // three dimensional
			
			for(int i=0;i<nums.length;i++)
			{
				for(int j=0;j<nums[i].length;j++)
				{
					nums[i][j]=(int)(Math.random()*10);
				}
			}
//			Example:
//
//				int nums[][] = {
//				    {1,2,3},
//				    {4,5,6,7},
//				    {8,9}
//				};
//
//				Internally:
//
//				nums[0] → {1,2,3}
//				nums[1] → {4,5,6,7}
//				nums[2] → {8,9}
//
//				Now look at this enhanced for loop:
//
//				for(int n[] : nums)
//
//				Meaning:
//
//				“Take each row array from nums one by one and store it in n”
//
//				First Iteration
//				n = nums[0]
//
//				So:
//
//				n = {1,2,3}
//
//				Then inner loop runs:
//
//				for(int m : n)
//
//				This takes each element from {1,2,3}
//
//				m = 1
//				m = 2
//				m = 3
//
//				Printed:
//
//				1 2 3
		for(int n[]:nums) {
			for(int m:n) {
				System.out.print(m+" ");
				
			}
			System.out.println();
			
		}
		
		}
		
	}

