package model;

public class AccountFactory {

    public static Account create(String type, int id, String name, double balance) {

        switch(type) {

            case "SAVINGS":
                return new SavingsAccount(id, name, balance);

            case "CURRENT":
                return new CurrentAccount(id, name, balance);

            case "FD":
                return new FixedDepositAccount(id, name, balance);

            default:
                throw new RuntimeException("Invalid account type");
        }
    }
}