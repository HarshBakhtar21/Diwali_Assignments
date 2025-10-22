
import java.util.Scanner;

class Multiplication{
    public static void main(String[] args) {
        System.err.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        multiplication(n);

        
    }
    public static void multiplication(int n){
        for (int i = 1; i < 10; i++) {
            System.err.println(n+" * "+i+" = "+n*i);
            
        }
    }
}