package SmVitaArray;

import java.util.Scanner;

public class Q2sol {
	public static void Bubble(int arr[]) {
		for (int turn = 0; turn < arr.length-1; turn++) {
			for (int i = 0; i < arr.length-1-turn; i++) {
				if(arr[i]>arr[i+1]) {
					int temp=arr[i];
					arr[i]=arr[i+1];
					arr[i+1]=temp;
				}
				
				
			}
		}
	}

	public static void main(String[] args) {
		int arr[]=new int[5];
		System.out.println("Enter the number");
		Scanner sc=new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		
		Bubble(arr);
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
		
	}
	
}
