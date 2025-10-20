import java.util.Scanner;

class FEven{
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        feven(n);

        
    }
    public static void feven(int n){
        int s=0;
        for(int i =2; i <= n; i+=2){
            s = s + i;
        }
        System.out.println("Sum of even number is "+s);
    }
}