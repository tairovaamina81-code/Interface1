package org.example.account4;

public class MainAccount {
    public static void main(String[] args) {
        Bank bank = new Bank();

        SavingsAccount s = new SavingsAccount();
        CurrentAccount c = new CurrentAccount();

        bank.addAccount(s);
        bank.addAccount(c);

        s.deposit(1000);
        s.calculateInterest();
        s.viewBalance();

        c.deposit(500);
        c.viewBalance();

    }
}
