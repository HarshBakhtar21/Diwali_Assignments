
import java.util.Scanner;

class GCD{
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Enter a number");
        int b = sc.nextInt();
        gcd(a,b);

    }
    public static void gcd(int a,int b){
        int gcd = 1;
        for (int i = 1; i <= a && i <= b; i++) {
            if(a % i == 0 && b % i == 0){
                gcd = i;
            }
        System.out.println("GCD of two number is"+gcd);
            
        }
    }

}