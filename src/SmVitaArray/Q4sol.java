package SmVitaArray;

import java.util.Scanner;

public class Q4sol {

	public static void main(String[] args) {
		int arr[]=new int[5];
		System.out.println("Enter the number");
		Scanner sc=new Scanner(System.in);
		for (int i = 0; i < arr.length; i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Enter the Key");
		int key=sc.nextInt();
		int size = arr.length;

        for (int i = 0; i < size; i++) {

            if (arr[i] == key) {

                // Shift elements to left
                for (int j = i; j < size - 1; j++) {
                    arr[j] = arr[j + 1];
                }

                size--;
                break;
            }
        }
        System.out.println("New array:");

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
	}

}
