package bankaccount;

public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // constructor() - initialize balance to zero
    public BankAccount() {
        this.balance = 0.0;
    }

    // deposit() - adds amount to balance
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        balance += amount;
    }

    // withdrawal() - subtracts amount from balance
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }
        balance -= amount;
    }

    // Getters and setters for firstName, lastName, and accountID
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    // getBalance() - returns balance
    public double getBalance() {
        return balance;
    }

    // Protected helper so subclasses can adjust balance safely
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    // accountSummary() - prints all account information
    public void accountSummary() {
        System.out.println("---- Account Summary ----");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.printf("Balance: $%.2f%n", balance);
    }
}

