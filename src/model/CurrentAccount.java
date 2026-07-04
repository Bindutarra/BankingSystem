package model;

public class CurrentAccount extends Account {

    double overdraft = 5000;

    public CurrentAccount(int id, String name, double balance) {
        super(id, name, balance, "CURRENT");
    }

    @Override
    public void withdraw(double amt) {
        if (balance + overdraft >= amt) {
            balance -= amt;
        }
    }

    @Override
    public void applyInterest() {
        // no interest
    }
}