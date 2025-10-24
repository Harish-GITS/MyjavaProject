import java.util.Scanner;

public class Swap1 {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		
		System.out.println("Before swap : a="+a+"; b="+b);
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("Before swap : a="+a+"; b="+b);
		scan.close();
	}

}
