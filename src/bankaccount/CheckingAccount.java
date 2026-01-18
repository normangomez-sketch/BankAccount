package bankaccount;

public class CheckingAccount extends BankAccount {
    private double interestRate;
    private static final double OVERDRAFT_FEE = 30.0;

    public CheckingAccount() {
        super();
        this.interestRate = 0.0;
    }

    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // processWithdrawal() - allows overdraft + charges $30 fee when overdraft occurs
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        double currentBalance = getBalance();

        // If sufficient funds, do a normal withdrawal (no fee)
        if (amount <= currentBalance) {
            withdrawal(amount);
            System.out.printf("Withdrawal approved: $%.2f%n", amount);
            System.out.printf("New balance: $%.2f%n", getBalance());
            return;
        }

        // Overdraft: allow withdrawal, assess fee, show negative balance
        double newBalance = currentBalance - amount - OVERDRAFT_FEE;
        setBalance(newBalance);

        System.out.printf("Overdraft withdrawal processed: $%.2f%n", amount);
        System.out.println("A $30 overdraft fee has been assessed.");
        System.out.printf("New balance (negative): $%.2f%n", getBalance());
    }

    // displayAccount() - displays superclass attributes + interest rate
    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate * 100);
    }
}

