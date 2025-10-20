import java.util.Scanner;

class FOdd{
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fodd(n);

        
    }
    public static void fodd(int n){
        int s=0;
        for(int i = 1; i <= n; i+=2){
            s = s + i;
        }
        System.out.println("Sum of odd number is "+s);
    }
}
