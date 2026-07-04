package model;

public class SavingsAccount extends Account {

    public SavingsAccount(int id, String name, double balance) {
        super(id, name, balance, "SAVINGS");
    }

    public void withdraw(double amt) {
        if (balance >= amt) balance -= amt;
    }

    public void applyInterest() {
        balance += balance * 0.04;
    }
}