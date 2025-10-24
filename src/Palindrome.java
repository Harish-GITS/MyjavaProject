import java.util.Scanner;
public class Palindrome {
	static int function(int n) {
		int store=0;
		while(n!=0) {
			int mod=n%10;
			store=store*10+mod;
			n/=10;
		}
		return store;
		
	}

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int rev=function(num);
		System.out.println("reversed digits = "+rev);
		
		if(num==rev) {
			System.out.println("Palindrome");
			
		}
		else {
			System.out.println("Not palindrome");
		}
		scan.close();
		
	}
}
