package SmVitaArray;

public class Q10sol {
	public static void count(int arr[]) {
		int largest=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			 largest=Math.max(largest, arr[i]);
		}
		System.out.println(largest+"\n");
		int count[]=new int[largest+1];
//		 for(int x:count) {
//			 System.out.println(x);//initial value of count aaray is zero
//		 }
		 System.out.println("-----");
		 for(int j=0;j<arr.length;j++) {
			 count[arr[j]]++;//count [arr[j]]+1 or//count[arr[j]] = count[arr[j]] + 1;
		 }
		 
//		 for(int x:count) {
//			 System.out.println(x);
//		 }
		 System.out.println("------");
		//sorting 
		 int j=0;
		 for (int i = 0; i < count.length; i++) {
			while(count[i]>0) {
				arr[j]=i;
				j++;
				count[i]--;//count[i]=count[i]-1;
			}
		}
	  for(int x:arr) {
		  System.out.print(x+" ");
	  }
	}
	
public static void main(String[] args) {
	int arr[]= {0,3,7,1,22,3,0,6,8,9,0};
	
	count(arr);
	
}
}
