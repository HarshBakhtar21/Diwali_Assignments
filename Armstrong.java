import java.util.Scanner;
class Armstrong{
    public static void main(String[] args){
        System.out.println("Enter a number");
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        String s = String.valueOf(n);
        int l = s.length();
        int number = n;
        int r = 0;
        double s1 = 0;
        while(n > 0){
            r = n % 10;
            n = n / 10;
            s1 = s1 + Math.pow(r,l);

        }
        if(s1 == number){
            System.out.println("It is armstrong number");

        }
        else{
            System.out.println("It is not a armstrong number");
        }
        


    }
}
