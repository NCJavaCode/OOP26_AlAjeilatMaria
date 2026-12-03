package observer;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private double balance;

    private List<BankAccountObserver> observers = new ArrayList<>();

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void addObserver(BankAccountObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(BankAccountObserver observer) {
        observers.remove(observer);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            notifyObservers();
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            notifyObservers();
        }
    }

    public double getBalance() {
        return balance;
    }

    private void notifyObservers() {
        for (BankAccountObserver observer : observers) {
            observer.update(balance);
        }
    }
}