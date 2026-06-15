package atmsimulator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMDAO atm = new ATMDAO();

        while (true) {
            System.out.println("\n--- ATM SIMULATOR ---");
            System.out.println("1. Create Account");
            System.out.println("2. View Account Details");
            System.out.println("3. Deposit Amount");
            System.out.println("4. Withdraw Amount");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    atm.createAccount(name, balance);
                    System.out.println("✅ Account created successfully.");
                    break;

                case 2:
                    System.out.println("--- Account Details ---");
                    for (Account a : atm.getAllAccounts()) {
                        System.out.println(a);
                    }
                    break;

                case 3:
                    System.out.print("Enter Account ID: ");
                    int depId = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();

                    if (atm.deposit(depId, depAmt)) {
                        System.out.println("✅ Amount deposited successfully.");
                    } else {
                        System.out.println("❌ Account not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account ID: ");
                    int witId = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double witAmt = sc.nextDouble();

                    if (atm.withdraw(witId, witAmt)) {
                        System.out.println("✅ Amount withdrawn successfully.");
                    } else {
                        System.out.println("❌ Insufficient balance or account not found.");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using ATM 🙏");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid option.");
            }
        }
    }
}
