package service;

import model.*;
import repository.BankRepository;

import java.util.*;

public class BankService {

    private BankRepository repo = new BankRepository();
    private TransactionService txService = new TransactionService();

    // ➕ ADD USER
    public void add(Account a) {
        repo.save(a);
    }

    // 🔍 FIND
    public Account find(int id) {
        return repo.find(id);
    }

    // 📋 LIST
    public List<Account> getAll() {
        return repo.getAll();
    }

    // 💰 DEPOSIT
    public void deposit(int id, double amt) {

        Account a = repo.find(id);

        if (a != null) {
            a.deposit(amt);
            repo.update(a);

            txService.add(new Transaction(id, id, "DEPOSIT", amt));
        }
    }

    // 💸 WITHDRAW
    public void withdraw(int id, double amt) {

        Account a = repo.find(id);

        if (a != null) {
            a.withdraw(amt);
            repo.update(a);

            txService.add(new Transaction(id, id, "WITHDRAW", amt));
        }
    }

    // 🔁 TRANSFER
    public void transfer(int from, int to, double amt) {

        Account a = repo.find(from);
        Account b = repo.find(to);

        if (a != null && b != null) {

            a.withdraw(amt);
            b.deposit(amt);

            repo.update(a);
            repo.update(b);

            txService.add(new Transaction(from, to, "TRANSFER", amt));
        }
    }

    public void applyInterest() {
        for (Account a : repo.getAll()) {
            a.applyInterest();
            repo.update(a);
        }
    }
    public List<Transaction> getTransactions() {
        return txService.getAll();
    }
}