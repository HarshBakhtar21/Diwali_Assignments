
import java.util.Scanner;

class PrimeN{
    public static void main(String[] args) {
        isprime();

        
    }
    public static void isprime(){
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        for(int i = 1;i <= n;i++){
            if(n % i ==0){
                count+=1;
            }
        }
        if(count == 2){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }    
        
    }   
        
}