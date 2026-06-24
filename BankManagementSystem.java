import java.util.Scanner;

class BankAccount {
int accountNumber;
String accountHolder;
double balance;

BankAccount(int accountNumber, String accountHolder, double balance) {
    this.accountNumber = accountNumber;
    this.accountHolder = accountHolder;
    this.balance = balance;
}

void deposit(double amount) {
    balance += amount;
    System.out.println(amount + " deposited successfully.");
}

void withdraw(double amount) {
    if (amount <= balance) {
        balance -= amount;
        System.out.println(amount + " withdrawn successfully.");
    } else {
        System.out.println("Insufficient Balance!");
    }
}

void checkBalance() {
    System.out.println("Current Balance: " + balance);
}

void displayAccountDetails() {
    System.out.println("\n--- Account Details ---");
    System.out.println("Account Number: " + accountNumber);
    System.out.println("Account Holder: " + accountHolder);
    System.out.println("Balance: " + balance);
}

}

public class BankManagementSystem {

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Account Number: ");
    int accountNumber = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Account Holder Name: ");
    String accountHolder = sc.nextLine();

    System.out.print("Enter Initial Balance: ");
    double balance = sc.nextDouble();

    BankAccount account =
            new BankAccount(accountNumber, accountHolder, balance);

    int choice;

    do {

        System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Balance");
        System.out.println("4. View Account Details");
        System.out.println("5. Exit");
        System.out.print("Enter Your Choice: ");

        choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter Deposit Amount: ");
                double depositAmount = sc.nextDouble();
                account.deposit(depositAmount);
                break;

            case 2:
                System.out.print("Enter Withdrawal Amount: ");
                double withdrawAmount = sc.nextDouble();
                account.withdraw(withdrawAmount);
                break;

            case 3:
                account.checkBalance();
                break;

            case 4:
                account.displayAccountDetails();
                break;

            case 5:
                System.out.println("Thank You for Using the System!");
                break;

            default:
                System.out.println("Invalid Choice!");
        }

    } while (choice != 5);

    sc.close();
}


}
