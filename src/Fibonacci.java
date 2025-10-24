
public class Fibonacci {

	public static void main(String[] args) {
		int n=10;
	int a=1;
	int b=1;
	int c;
	 System.out.print(a+" "+b);
		for(int i=1;i<n-1;i++) {
		
		c=b+a;
		a=b;
		b=c;
		
		System.out.print(" "+c);	
		
		
		}
	}

}
