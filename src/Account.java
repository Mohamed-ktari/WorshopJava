public abstract class Account implements Transaction {
    private String owner;
    private double balance;
    private AccountStatus status;
    private static int accountCount = 0;

    public Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        this.status=AccountStatus.ACTIVE;
        accountCount++;
    }


    public abstract void showInfo();

    public static int getAccountCount() {
        return accountCount;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    protected String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (this.status==AccountStatus.ACTIVE) {
            balance += amount;
        }
        else {
            System.out.println("Sorry "+this.owner+" but your account is inactive");
        }
    }


}