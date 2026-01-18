package bankaccount;

public class BankTest {
    private static void printStep(String stepTitle) {
        System.out.println("\n--- " + stepTitle + " ---");
    }

    private static void printBalance(String label, BankAccount acct) {
        System.out.printf("%s Balance: $%.2f%n", label, acct.getBalance());
    }

    public static void main(String[] args) {

        // =========================================================
        // Test Case 1: BankAccount step-by-step
        // =========================================================
        System.out.println("========== TEST CASE 1: BankAccount Transactions ==========");

        BankAccount ba = new BankAccount();
        ba.setFirstName("Norman");
        ba.setLastName("Gomez");
        ba.setAccountID(1001);

        printStep("Initial State");
        ba.accountSummary();

        printStep("Deposit $500.00");
        printBalance("Before", ba);
        ba.deposit(500.00);
        printBalance("After ", ba);

        printStep("Withdraw $125.50");
        printBalance("Before", ba);
        ba.withdrawal(125.50);
        printBalance("After ", ba);

        printStep("Final Summary");
        ba.accountSummary();


        // =========================================================
        // Test Case 2: CheckingAccount normal withdrawal (no fee)
        // =========================================================
        System.out.println("\n========== TEST CASE 2: CheckingAccount Normal Withdrawal ==========");

        CheckingAccount ca = new CheckingAccount(0.02); // 2% interest
        ca.setFirstName("Norman");
        ca.setLastName("Gomez");
        ca.setAccountID(2001);

        printStep("Initial State");
        ca.displayAccount();

        printStep("Deposit $200.00");
        printBalance("Before", ca);
        ca.deposit(200.00);
        printBalance("After ", ca);

        printStep("Process Withdrawal $50.00 (Should NOT overdraft)");
        printBalance("Before", ca);
        ca.processWithdrawal(50.00);
        printBalance("After ", ca);

        printStep("Final Summary");
        ca.displayAccount();


        // =========================================================
        // Test Case 3: CheckingAccount overdraft withdrawal (fee applied)
        // =========================================================
        System.out.println("\n========== TEST CASE 3: CheckingAccount Overdraft Withdrawal ==========");

        CheckingAccount ca2 = new CheckingAccount(0.01); // 1% interest
        ca2.setFirstName("Norman");
        ca2.setLastName("Gomez");
        ca2.setAccountID(2002);

        printStep("Initial State");
        ca2.displayAccount();

        printStep("Deposit $100.00");
        printBalance("Before", ca2);
        ca2.deposit(100.00);
        printBalance("After ", ca2);

        printStep("Process Withdrawal $150.00 (Should overdraft + fee)");
        printBalance("Before", ca2);
        ca2.processWithdrawal(150.00);
        printBalance("After ", ca2);

        printStep("Final Summary");
        ca2.displayAccount();


        // =========================================================
        // Test Case 4: Invalid inputs
        // =========================================================
        System.out.println("\n========== TEST CASE 4: Invalid Inputs ==========");

        printStep("Deposit -$10.00 (Invalid)");
        printBalance("Before", ca2);
        ca2.deposit(-10.00);
        printBalance("After ", ca2);

        printStep("Process Withdrawal $0.00 (Invalid)");
        printBalance("Before", ca2);
        ca2.processWithdrawal(0.00);
        printBalance("After ", ca2);

        printStep("Final Summary After Invalid Attempts");
        ca2.displayAccount();
    }
}
