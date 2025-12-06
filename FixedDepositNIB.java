import java.util.Scanner;

public class FixedDepositNIB{
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        
        System.out.println("---Welcome to NIB fixed deposits---");
        
        char choice = 'y';
        
        while(choice == 'y'){
            
            System.out.println("Enter the desired Principal Amount: ");
            double P = scan.nextDouble();
            
            if(P < 100){
                System.out.println("The minimum deposit is 1000");
            }
            
            System.out.println("Enter the annual interest rate: ");
            double annual_rate = scan.nextDouble();
            
            if(annual_rate < 8 || annual_rate > 12){
                System.out.println("The current Nepali rate is 8 to 12 %");
                
            }
            
            System.out.println("Enter duration (in years) ");
            int years = scan.nextInt();
            
            if(years < 1 || years > 5){
                System.out.println("Duration is 5 years max ");
                
            }
            
            int month = years * 12;
            
            double monthlyrate = annual_rate / 12 / 100;
            double A = P;
            for (int i = 1; i <= month; i++) {
                A = A + (A * monthlyrate);
            }
            
            double feeRate = 0.005;
            double fee = A * feeRate;
            
            double FinalAmount = A - fee;
            
            System.out.println("\n--- FD Calculation Result ---");
            System.out.println("Principal (P): Rs. " + P);
            System.out.println("Annual Rate: " + annual_rate + "%");
            System.out.println("Monthly Rate: " + monthlyrate);
            System.out.println("Duration: " + years + " years (" + month + " months)");
            System.out.println("Maturity Amount (A): Rs. " + A);
            System.out.println("Processing Fee (0.5%): Rs. " + fee);
            System.out.println("Final Amount Received: Rs. " + FinalAmount);

            
            System.out.println("Would you like to calculate again?");
            choice = scan.next().charAt(0);
        }
        
        System.out.println("Thanks bye");
        
    }
}