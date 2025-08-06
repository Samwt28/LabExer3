
public class SavingsAccount {
    private double balance;
    public static double interestRate = 0;
    
    public SavingsAccount() {
        this.balance = 0.0;
    }
    public static void
        setInterestRate(double newRate) {
        interestRate = newRate;    
            }
    public static double
        getInterestRate() {
            return interestRate;
        }  
    public double getBalance() {
       return balance; 
    }  
    public void deposit(double amount){
       balance += amount;    
    }
    public double withdraw(double amount) {
        if (balance >= amount){
            balance -= amount;
            interestRate -= amount;
            addInterest();
    }   else {
            System.out.println("Insufficient balance. Withdrawal skipped");
        } 
        return balance; 
    }
    public void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
    }
    public static void showBalance(SavingsAccount account) {
        System.out.printf ("The current balance is: $%.2f\n" + account.getBalance());
    }

    
}
        
    


