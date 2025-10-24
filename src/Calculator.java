import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		
Scanner scan=new Scanner(System.in);
System.out.println("Enter the Input number 1 ");
int input1=scan.nextInt();
System.out.println("Enter the Input number 2 ");
int input2=scan.nextInt();

int sol;
System.out.println("Enter the mathamatical operator like +,-,*,/");
char math=scan.next().charAt(0);

switch(math){

case '+':
	System.out.println("You entered  "+input1+" as number 1 and  "+input2+" as number 2");
	sol=input1+input2;
	System.out.println(input1+" + "+input2+" = "+sol);
	break;

case '-':
	System.out.println("You entered  "+input1+" as number 1 and  "+input2+" as number 2");
	sol=input1+input2;
	System.out.println(input1+" - "+input2+" = "+sol);
	break;
	
case '*':
	System.out.println("You entered  "+input1+" as number 1 and  "+input2+" as number 2");
	sol=input1+input2;
	System.out.println(input1+" * "+input2+" = "+sol);
	break;
	
case '/':
	System.out.println("You entered  "+input1+" as number 1 and  "+input2+" as number 2");
	sol=input1+input2;
	System.out.println(input1+" / "+input2+" = "+sol);
	break;
	
case '%':
	System.out.println("You entered  "+input1+" as number 1 and  "+input2+" as number 2");
	sol=input1+input2;
	System.out.println(input1+" % "+input2+" = "+sol);
	break;
	
}
scan.close();
	}

}
