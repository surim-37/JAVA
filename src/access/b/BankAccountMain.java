package access.b;

public class BankAccountMain {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(10000);
        account.withraw(5000);
        System.out.println("금액: " +account.getBalance());
    }
}
