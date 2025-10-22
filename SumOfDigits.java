
import java.util.Scanner;

class SumOfDigits{
    public static void main(String[] args) {
        System.err.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sum(n);
        
    }
    public static void sum(int n){
        int s = 0;
        int r = 0;
        int number = n;
        while(n > 0){
            r = n % 10;
            n = n / 10;
            s = s + r;
        }
        System.err.println("Sum of digits of "+number+"is"+s);
    }
}
