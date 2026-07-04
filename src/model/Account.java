package model;

public abstract class Account {

    protected int accountNumber;
    protected String name;
    protected double balance;
    protected String type;

    public Account(int id, String name, double balance, String type) {
        this.accountNumber = id;
        this.name = name;
        this.balance = balance;
        this.type = type;
    }

    public int getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public double getBalance() { return balance; }
    public String getType() { return type; }

    public void setBalance(double b) { this.balance = b; }

    // ✅ COMMON METHOD (IMPORTANT FIX)
    public void deposit(double amt) {
        balance += amt;
    }

    public abstract void withdraw(double amt);
    public abstract void applyInterest();
}