import java.util.Scanner;


public class LeapYear {
	
	public static void main(String[] args) {
	
		int year;
		Scanner scan=new Scanner(System.in);
		
		year=scan.nextInt();
		scan.close();
		
		if((year%4==0)  && (year%100!=0) || (year%400==0)){
			
			System.out.println("The given "+year+" year is leap year");
		}
		else {
			System.out.println("The given "+year+" year is not a leap year");
		}
	}
}
