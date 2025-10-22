public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String owner, double balance, double interestRate) {
        super(owner, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        this.setBalance(this.getBalance()+this.getBalance()*interestRate);
    }

    @Override
    public void withdraw(double amount) {
        if(this.getStatus()==AccountStatus.ACTIVE) {
            if (amount <= this.getBalance()) {
                this.setBalance(this.getBalance() - amount);
            } else {
                System.out.println("Sorry " + this.getOwner() + " but your account doesn't have enough money");
            }
        }
        else{
            System.out.println("Sorry "+this.getOwner()+" but your account is inactive");
        }
    }

    @Override
    public void showInfo() {
        System.out.println(this.getStatus() + " Savings Account | Owner: " + getOwner() + ", Balance: " + this.getBalance());
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
}
