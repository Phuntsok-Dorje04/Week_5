import java.util.Scanner;

public class calc{
    public static void main(String [] args){
        
        Scanner scan = new Scanner(System.in);
        
        boolean running = true;
        
        while(running){
            System.out.println("---Welcome to calculater!!!---");
            System.out.println("Enter a number: ");
            double num_1 = scan.nextDouble();
            System.out.println("Enter another number: ");
            double num_2 = scan.nextDouble();
            System.out.println("Please pick an operation:\n+\n-\n*\n/"); 
            char choice = scan.next().charAt(0);
            
            double result = 0;
            
            switch(choice){
                case '+':
                    result = num_1 + num_2;
                    System.out.println("The result is " + result);
                    break;
                case '-':
                    result = num_1 - num_2;
                    System.out.println("The result is " + result);
                    break;
                case '*':
                    result = num_1 * num_2;
                    System.out.println("The result is " + result);
                    break;
                case '/':
                    result = num_1 / num_2;
                    System.out.println("The result is " + result);
                    break;
                
                default:
                    System.out.println("INVALID!");
                    break;
                    
                
            }
            
            System.out.println("Do you want to do again?");
            String again = scan.nextLine();
            scan.nextLine();
            if(again.equals("no")){
                running = false;
                System.out.println("GOODBYE!");
                
            }
            
            
        }
        
        
    }
    
}