package oops.atm;


public class ATMApplication {

    public static void main(String[] args) {

        BankAccount account =
                new BankAccount("Sangaru Viswanadham", 100000, 1203);

        ATM atm = new ATM(account);

        atm.startATM();
    }
}