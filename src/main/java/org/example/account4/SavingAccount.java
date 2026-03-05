package org.example.account4;

class SavingsAccount implements Account {

    double balance = 0;

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void calculateInterest() {
        double interest = balance * 0.05;
        System.out.println("Interest: " + interest);
    }

    public void viewBalance() {
        System.out.println("Savings Balance: " + balance);
    }
}
