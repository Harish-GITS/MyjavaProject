
import java.util.Scanner;

public class LCM {
	
	static int gcdNum(int a,int b) {
		
		if(b==0) {
			return a;
			
		}
		else 
			return gcdNum(b,a%b);
	}
	
	static int lcmNum(int a,int b,int gcd) {
		
		return Math.abs(a*b)/gcd;
	}

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number 1");

		int a=sc.nextInt();
		System.out.println("Enter number 2");

		int b=sc.nextInt();
		int gcdnum =gcdNum(a,b);
		int lcm=lcmNum(a,b,gcdnum);
		System.out.println("GCD = "+gcdnum);
		System.out.println("GCD = "+lcm);

		sc.close();
	}

}
