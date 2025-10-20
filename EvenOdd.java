
import java.util.Scanner;

class EvenOdd{
    public static void main(String[] args) {
        System.err.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        evenodd(n);
       
    }
    public static void evenodd(int n){
        if(n % 2 == 0){
            System.err.println("Even");
        }
        else{
            System.err.println("Odd");
        }
    }
}