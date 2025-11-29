package array;

public class Reverese {
	  
	
	
	public static void reverse(int data[]) {
		int d=data.length;
		int reverse_data[]=new int[d];
		reverse_data[0]=data[d-1];
		for(int i=1;i<data.length;i++) {
			for(int j=i+1;j<=i+1;j++) {
			reverse_data[i]=data[d-j];
			}
		}
		for(int l:reverse_data) {
			System.out.println(l);
		}
		System.out.println();
	}

	public static void reverse1(int data[]) {
		int first=0;int last=data.length-1;
		
		while(first<last) {
			int temp=data[last];
	       data[last]=data[first];
	       data[first]=temp;
	       first++;
	       last--;
		}
		for(int m:data) {
			System.out.println(m);
		}
	}
public static void main(String[] args) {
	int data[]= {1,2,3,4,5,6};
	reverse(data);
	reverse1(data);
}
}
