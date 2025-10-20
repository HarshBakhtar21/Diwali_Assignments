import java.util.Scanner;
class Palindrome{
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
        int number = n;
        while(n > 0){
            remainder = n % 10;
            n = n / 10;
            digits = digits * 10 + remainder;


        }
        //System.out.println(digits);
        if(number == digits){
            System.out.println("The number is palindrome "+number);
        }
        else{
            System.out.println("The number is not a palindrome");
        }
        
    }
}
