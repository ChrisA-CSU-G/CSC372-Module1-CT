public class BankTest {
    public static void main(String[] args) {
        CheckingAccount acct = new CheckingAccount();

        acct.setFirstName("Chris");
        acct.setLastName("Arrow");
        acct.setAccountID(1001);
        acct.setInterestRate(0.015); // 1.5%

        acct.deposit(100.00);
        acct.displayAccount();

        System.out.println();

        // withdrawal
        acct.processWithdrawal(40.00);

        System.out.println();

        // Overdraft withdrawal
        acct.processWithdrawal(100.00);

        System.out.println();
        acct.displayAccount();
    }
}