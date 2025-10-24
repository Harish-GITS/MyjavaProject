
import java.util.Scanner;
public class Amstrong {

    
    static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;
        int digits = String.valueOf(num).length();

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        System.out.println("Armstrong numbers between 1 and 10000:");
       
        Scanner sc=new Scanner(System.in);
        int end= sc.nextInt();
        for (int i = 1; i <= end; i++) {
            if (isArmstrong(i)) {
                System.out.println(i);
            }
            sc.close();
        }
    }
}

