
import java.util.Scanner;

class LCM{
    public static void main(String[] args) {
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("Enter a number");
        int b = sc.nextInt();
        
        lcm(a,b);
    }
    public static void lcm(int a,int b){
        int ans = (a > b) ? a:b;
        while (true) { 
            if(ans % a == 0 && ans % b == 0){
                break;

            }
            ans++;
            
        }
        System.out.println("LCM of "+a+" "+b+"is"+ans);
    }
} 