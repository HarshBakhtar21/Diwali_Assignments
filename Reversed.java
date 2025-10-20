import java.util.Scanner;
class Reversed{
    public static void main(String[] args){
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        reversed(n);

    }
    public static void reversed(int n){
        // 123
        // 123 % 10 = 3
        // 123 / 10 = 12 12 > 0
        // rem = 3 * 10 
        // rem = 
        int remainder = 0;
        int digits = 0;
        while(n > 0){
            remainder = n % 10;
            n = n / 10;
            digits = digits * 10 + remainder;


        }
        System.out.println("Reversed digits is "+digits);
    }
}