
public class Prime {
	
	static int  primeFun(int n) {
		
		int count=0;
		
		for(int i=2;i<n;i++) {
			
			if(n%i==0) {
				count++;
			}
			
		}
		return count;
	}

	public static void main(String[] args) {
		
		int num=15;
		int count=primeFun(num);
		
		if(count==0) {
			System.out.println("The number is prime");
		}
		else {
			System.out.println("The number is not prime");
		}
	}

}
