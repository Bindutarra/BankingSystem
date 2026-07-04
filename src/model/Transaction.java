package model;

import java.time.LocalDateTime;

public class Transaction {

    public int fromAcc;
    public int toAcc;
    public String type;
    public double amount;
    public LocalDateTime time;

    public Transaction(int fromAcc, int toAcc, String type, double amount) {
        this.fromAcc = fromAcc;
        this.toAcc = toAcc;
        this.type = type;
        this.amount = amount;
        this.time = LocalDateTime.now();
    }

    public Transaction(int fromAcc, int toAcc, String type, double amount, LocalDateTime time) {
        this.fromAcc = fromAcc;
        this.toAcc = toAcc;
        this.type = type;
        this.amount = amount;
        this.time = time;
    }
}