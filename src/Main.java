public class Main {
    public static void main(String[] args) {
        Account account1 = new SavingsAccount("Alice", 1000, 0.05);
        Account account2 = new CheckingAccount("Bob", 500);

        account1.deposit(200);
        account2.setStatus(AccountStatus.INACTIVE);
        account2.withdraw(50);


        account1.showInfo();
        account2.showInfo();


        Transaction account3 = new SavingsAccount("Charlie", 700, 0.03);
        account3.deposit(100);
        account3.withdraw(50);
        ((Account)account3).showInfo();


        System.out.println("Total accounts created: " + Account.getAccountCount());
    }
}
