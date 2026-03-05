package org.example.account4;
import java.util.ArrayList;

class Bank {

    ArrayList<Account> accounts = new ArrayList<>();

    void addAccount(Account acc) {
        accounts.add(acc);
    }

}
