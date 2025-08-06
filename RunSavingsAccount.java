import java.util.Scanner;
public class RunSavingsAccount {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        System.out.print("Enter interest rate (e.g, 0.05 for 5%): ");
        double rate = scanner.nextDouble();
       
        SavingsAccount.setInterestRate(rate);
        SavingsAccount Savings = new SavingsAccount();
       
        System.out.print("Enter amount to deposit");
            double firstDeposit = scanner.nextDouble();
            Savings.deposit(firstDeposit);
            
        System.out.print("Press D to deposit again or W to withdraw: ");
            char action = scanner.next().toUpperCase().charAt(0);
            
            if (action == 'D') {
                System.out.print("Enter additional deposit amount: ");
                    double secondDeposit = scanner.nextDouble();
                    Savings.deposit(secondDeposit);
            }   else if (action == 'W') {
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    Savings.withdraw(withdrawAmount);
            }   else {
                    System.out.println("Invalid option. No transaction made.");
                    
            }
    SavingsAccount.showBalance(Savings);
        
        if (Savings.getBalance() > 1000) {
            Savings.addInterest();
            System.out.println("Balance exceeded 1000. Interest applied.");
            
            SavingsAccount.showBalance(Savings);
        }
        scanner.close();
   } 
}
