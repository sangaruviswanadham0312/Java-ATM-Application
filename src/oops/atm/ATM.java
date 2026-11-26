package oops.atm;

import java.util.Scanner;

public class ATM {

    BankAccount account;
    Scanner sc = new Scanner(System.in);

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void startATM() {

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (account.verifyPin(enteredPin)) {

            System.out.println("\nWelcome " + account.getAccountHolder());

            int choice;

            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Change PIN");
                System.out.println("5. Exit");

                System.out.print("Enter Your Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Available Balance: "
                                + account.getBalance());
                        break;

                    case 2:
                        System.out.print("Enter Deposit Amount: ");
                        double deposit = sc.nextDouble();
                        account.deposit(deposit);
                        break;

                    case 3:
                        System.out.print("Enter Withdraw Amount: ");
                        double withdraw = sc.nextDouble();
                        account.withdraw(withdraw);
                        break;

                    case 4:
                        System.out.print("Enter Old PIN: ");
                        int oldPin = sc.nextInt();

                        if (account.verifyPin(oldPin)) {

                            System.out.print("Enter New PIN: ");
                            int newPin = sc.nextInt();

                            System.out.print("Confirm New PIN: ");
                            int confirmPin = sc.nextInt();

                            if (newPin == confirmPin) {
                                account.changePin(newPin);
                            } else {
                                System.out.println("New PIN and Confirm PIN are not matching!");
                            }

                        } else {
                            System.out.println("Incorrect Old PIN!");
                        }
                        break;
                    case 5:
                        System.out.println("Thank You for Using ATM!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

        } else {
            System.out.println("Incorrect PIN! Access Denied.");
        }
    }
}