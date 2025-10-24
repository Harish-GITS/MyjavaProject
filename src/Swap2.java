import java.util.Scanner;

public class Swap2 {

	public static void main(String[] args) {

		Scanner scan=new Scanner(System.in);
		int a=scan.nextInt();
		int b=scan.nextInt();
		System.out.println("Before swap : a="+a+"; b="+b);
		int temp=a;
		a=b;
		b=temp;
		
		System.out.println("Before swap : a="+a+"; b="+b);
		scan.close();

	}

}
