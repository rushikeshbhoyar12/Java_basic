package SmVitaArray;

import java.util.Scanner;

public class Q3sol {
	public static void Binary(int arr[],int key) {
		int si=0;
		int ei=arr.length-1;

		while(si<=ei) {
			int mid=(si+ei)/2;
			if(arr[mid]==key) {
				System.out.println("key found : "+arr[mid]+" \nmid :"+mid);
				return;
			}
			else if(arr[mid]<key) {
				si=mid+1;
			}
			else {
				ei=mid-1;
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
		int key =10;  
		Binary(arr,key);
	}
}
