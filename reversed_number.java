import java.util.Scanner;

public class reversed_number{
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Enter a positive number: ");
        int num = scan.nextInt();
        
        int reversed_ = 0;
        
        while(num > 0){
            int digit = num%10;
            reversed_ = reversed_ * 10 + digit;
            num = num/10;
        }
        System.out.println(reversed_);
        
        
    }
    
}