package model;

public class FixedDepositAccount extends Account {

    public FixedDepositAccount(int id, String name, double balance) {
        super(id, name, balance, "FD");
    }

    @Override
    public void withdraw(double amt) {
        balance -= amt * 1.02; // penalty
    }

    @Override
    public void applyInterest() {
        balance += balance * 0.065;
    }
}