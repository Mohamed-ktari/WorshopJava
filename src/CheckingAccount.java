public class CheckingAccount extends Account {
    private double fee = 1.2;

    public CheckingAccount(String owner, double balance) {
        super(owner, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (this.getStatus() == AccountStatus.ACTIVE) {
            if (amount + fee < this.getBalance()) {
                this.setBalance(this.getBalance() - amount - fee);
            }
            else {
            System.out.println("Sorry " + this.getOwner() + " but your account doesn't have enough money");
            }
        }
        else{
        System.out.println("Sorry "+this.getOwner()+" but your account is inactive");
        }
    }

    @Override
    public void showInfo() {
        System.out.println(this.getStatus() + " Checking Account | Owner: " + getOwner() + ", Balance: " + getBalance());
    }
}

