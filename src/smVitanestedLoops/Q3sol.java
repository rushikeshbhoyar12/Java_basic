package smVitanestedLoops;

public class Q3sol {
	public static void SimpleStar(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		
		System.out.println("-----");
	}
	public static void SimpleStar1(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i);
			}
			System.out.println();
		}
		
		System.out.println("-----");
	}
	public static void SimpleStar2(int n) {
		for(int i=1;i<=n;i++) {
			if(i==3) {
				System.out.print("\n");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(i);
				
				
			}
			System.out.println();
		}
		
		System.out.println("-----");
	}
	public static void SimpleStar3(int n) {		int num=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(num);
				num++;
			}
			System.out.println();
		}
		
		System.out.println("-----");
	}
	public static void SimpleStar4(int n) {		
	for(int i=1;i<=n;i++) {
		for (int j = 1; j <= n-i; j++) {
			System.out.print(" ");
		}
		for(int j=1;j<=i;j++) {
			System.out.print(j);
			
		}
		System.out.println();
	}
	System.out.println("-----");
	}
	
	
	public static void SimpleStar5(int n) {		
		for(int i=1;i<=n;i++) {
			
			int num=0;
			for(int j=1;j<=i;j++) {
				System.out.print(num+i);
				num--;
			}
			System.out.println();
		}
		
		System.out.println("-----");
}
	public static void SimpleStar6(int n) {		
		for(int i=1;i<=n;i++) {
			for (int j = 1; j <= n-i; j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(j);
				
			}
			  // decreasing numbers
	        for (int j = i - 1; j >= 1; j--) {
	            System.out.print(j);
	        }
			System.out.println();
		}
		
		System.out.println("-----");
		}
	
	
	public static void SimpleStar7(int n) {		
		for(int i=1;i<=n;i++) {
			for (int j = 1; j <= n-i; j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(j);
				
			}
			  // decreasing numbers
	        for (int j = i - 1; j >= 1; j--) {
	            System.out.print(j);
	        }
			System.out.println();
		}
		for(int i=n-1;i>=1;i--) {
			for (int j = 1; j <= n-i; j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(j);
				
			}
			  // decreasing numbers
	        for (int j = i-1; j >= 1; j--) {
	            System.out.print(j);
	        }
			System.out.println();
		}
		
		System.out.println("-----");
		}
	
	public static void SimpleStar8(int n) {

		  for (int i = n; i >= 1; i--) {

		        // spaces
		        for (int j = 1; j <= n - i; j++) {
		            System.out.print(" ");
		        }

		        // decreasing
		        for (int j = i; j >= 1; j--) {
		            System.out.print(j);
		        }

		        // increasing
		        for (int j = 2; j <= i; j++) {
		            System.out.print(j);
		        }

		        System.out.println();
		    }

	    System.out.println("-----");
	}
	
	public static void SimpleStar9(int n) {		
		int num=1;
		for(int i=1;i<=n;i++) {
			for (int j = 1; j <= n-i; j++) {
				System.out.print(" ");
			}
			
			for(int j=1;j<=i;j++) {
				System.out.print(num);
				
			}
			  // decreasing numbers
	        for (int j = i - 1; j >= 1; j--) {
	            System.out.print(num);
	        }
			System.out.println();
			num++;
		}
		
		System.out.println("-----");
		}
	public static void SimpleStar10(int n) {		
		
		for(int i=1;i<=n;i++) {
			for (int j = 1; j <= n-i; j++) {
				System.out.print(" ");
			}
			
			for(int j=i-1 ;j>=0;j--) {
				System.out.print(j);
				
			}
			int num=1;
			  // decreasing numbers
	        for (int j = i-1; j >= 1; j--) {
	            System.out.print(num);
	            num++;
	        }
			System.out.println();
			
		}
		
		System.out.println("-----");
		}
	
public static void SimpleStar11(int n) {		
	char ch = 'y';

    for (int i = 1; i <= n; i++) {

        // spaces
        for (int j = 2; j <= i; j++) {
            System.out.print(" ");
        }

        // decreasing
        for (char k = (char)(ch + 1); k >= (char)(ch + i - 1); k--) {
            System.out.print(k);
        }

        // increasing
        for (char k = (char)(ch + i - 2); k <= (char)(ch + 1); k++) {
            System.out.print(k);
        }

        System.out.println();
    }
		
		System.out.println("-----");
		}
public static void SimpleStar12(int n) {		
		
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print((char)('a'+j-1));
		}
		System.out.println();
	}
	
	System.out.println("-----");
		
		}

public static void SimpleStar13(int n) {		
	
	for(int i=1;i<=n;i++) {
		for (int j = 1; j <= n-i; j++) {
			System.out.print(" ");
			
			
		}
		
		for(int j=1;j<=i;j++) {
			System.out.print("* ");
			
		}
		  
		System.out.println();
		
	}
	
	System.out.println("-----");
	}

public static void SimpleStar14(int n) {		
	
	for(int i=1;i<=n;i++) {
		for (int j = 1; j <=1; j++) {
			if(i==2) {
				System.out.print("");
			}
			else {
				System.out.print(" ");
			}
			
		}
		
		for(int j=1;j<=n-1;j++) {
			
			if(i==2) {
				System.out.print("*  ");
			}else {
				System.out.print("*");
			}
			
		}
		  
		System.out.println();
		
	}
	
	System.out.println("-----");
	}
public static void SimpleStar15(int n) {		
	  for (int i = 1; i <= n; i++) {

	        // spaces before first star
	        for (int j = 1; j <= n - i; j++) {
	            System.out.print("-");
	        }

	        // first star(s)
	        if (i == 1) {
	            System.out.print("**");
	        } else {
	            System.out.print("*");
	        }

	        // spaces between / after stars
	        for (int j = 1; j <= 2 * i - 2; j++) {
	            System.out.print("-");
	        }

	        // second star
	        if (i != 1) {
	            System.out.print("*");
	        }

	        // remaining spaces
	        for (int j = 1; j <= n - i; j++) {
	            System.out.print("-");
	        }

	        System.out.println();
	    }
	
	System.out.println("-----");
	}

	
	
	public static void main(String[] args) {
		
		SimpleStar(3);
		SimpleStar1(3);
		SimpleStar2(3);
		SimpleStar3(3);
		SimpleStar4(3);
		SimpleStar5(3);
		SimpleStar6(3);
		SimpleStar7(3);
		SimpleStar8(3);
		SimpleStar9(3);
		SimpleStar10(3);
		SimpleStar11(3);
		SimpleStar12(3);
		SimpleStar13(4);
		SimpleStar14(3);
		SimpleStar15(3);
	}

}
