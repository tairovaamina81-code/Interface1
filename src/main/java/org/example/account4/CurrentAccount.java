package org.example.account4;

class CurrentAccount implements Account {

    double balance = 0;

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void calculateInterest() {
        System.out.println("No interest for current account");
    }

    public void viewBalance() {
        System.out.println("Current Balance: " + balance);
    }
}
