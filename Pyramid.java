
import java.util.Scanner;

class Pyramid{
    public static void main(String[] args) {
        System.err.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pyramid(n);

        
    }
    public static void pyramid(int n){
        for (int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++){
                System.err.println(j);
            }
            
        }
    }
}