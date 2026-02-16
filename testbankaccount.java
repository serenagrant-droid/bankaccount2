public class TestBankAccount {
    public static void main(String[] args) {

        CheckingAccount myAccount = new CheckingAccount(2.5);

        myAccount.setFirstName("Serena");
        myAccount.setLastName("Lee");
        myAccount.setAccountID(12345);

        myAccount.deposit(200);
        myAccount.processWithdrawal(250); // triggers overdraft

        myAccount.displayAccount();
    }
}
