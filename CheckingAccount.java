public class CheckingAccount extends BankAccount {
    // interest rate
    private double interestRate;

    public CheckingAccount() {
        super();
        this.interestRate = 0.0;
    }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    // withdrawl with overdraft fee
    public void processWithdrawal(double amount) {
        double startingBalance = getBalance();

        // from BankAccount
        withdrawal(amount);

        if (startingBalance - amount < 0) {
            withdrawal(30.0);

            System.out.println("Overtraft Alert - $30 fee assessed");
            System.out.printf("New balance: $%.2f%n", getBalance());
        } else {
            System.out.printf("Withdrawal processed. New balance: $%.2f%n", getBalance());
        }
    }

    // display Checking Account
    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate * 100);
    }
}