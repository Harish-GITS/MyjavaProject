import java.util.Scanner;
public class ReverseNum {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		scan.close();
		int store=0;
		while(num!=0) {
			int mod=num%10;
			
			store=store*10+mod;
			
			num/=10;
			
		}
		
		System.out.println("The Reversed digits = "+store);
		
		
	}

}
