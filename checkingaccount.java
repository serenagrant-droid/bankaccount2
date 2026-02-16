public class CheckingAccount extends BankAccount {

    private double interestRate;

    // Constructor
    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    // Overdraft withdrawal with $30 fee
    public void processWithdrawal(double amount) {
        balance -= amount;

        if (balance < 0) {
            balance -= 30; // overdraft fee
            System.out.println("Overdraft! A $30 fee has been assessed.");
        }
    }

    // Display account info including interest rate
    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}
