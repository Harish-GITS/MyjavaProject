
public class Factorial1 {

	public static void main(String[] args) {
	
		int fact=1;
		int num=7;
		for(int i=num;i>1;i--) {
			fact=fact*i;
		}
		System.out.println("The factorial of "+num+ " is "+fact);

	}

}
