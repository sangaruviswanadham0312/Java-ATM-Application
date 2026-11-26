package oops.atm;

public class BankAccount {

    private String accountHolder;
    private double balance;
    private int pin;

    public BankAccount(String accountHolder, double balance, int pin) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean verifyPin(int enteredPin) {
        return pin == enteredPin;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        }
        else if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Please Collect Your Cash!");
        }
        else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void changePin(int newPin) {
        if (newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
            System.out.println("PIN Changed Successfully!");
        } else {
            System.out.println("PIN must be 4 digits!");
        }
    }
}