public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // initialize balance to zero
    public BankAccount() {
        this.balance = 0.0;
    }

    // deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
    }

    // withdrawal
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        balance -= amount;
    }

    // setters and getters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAccountID() { return accountID; }
    public void setAccountID(int accountID) { this.accountID = accountID; }

    // get balance
    public double getBalance() { return balance; }

    // print all info
    public void accountSummary() {
        System.out.println("----- Account Summary -----");
        System.out.println("First Name : " + firstName);
        System.out.println("Last Name  : " + lastName);
        System.out.println("Account ID : " + accountID);
        System.out.printf ("Balance    : $%.2f%n", balance);
    }
}