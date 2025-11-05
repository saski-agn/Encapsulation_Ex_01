import java.util.Scanner;
void main() {
    Scanner scanner = new Scanner(System.in);
    BankAccounts newAccount = new BankAccounts("00-10-412-958", 1000.0, "Zaz");

    int choice;
    do {
        System.out.println("\n=== Bank Menu ===");
        System.out.println("1. Deposit :");
        System.out.println("2. Withdraw :");
        System.out.println("3. Balance:");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
        choice = scanner.nextInt();
        switch (choice) {
            case 1:
                System.out.print("Enter deposit amount: ");
                double depositAmount = scanner.nextDouble();
                newAccount.deposit(depositAmount);
                break;
            case 2:
                System.out.print("Enter withdrawal amount: ");
                double withdrawalAmount = scanner.nextDouble();
                newAccount.withdraw(withdrawalAmount);
                break;
            case 3:
                System.out.println("Current Balance: " + newAccount.getBalance());
                break;
            case 4:
                System.out.println("Thank you for use bank!");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    } while (choice != 4);

    scanner.close();

}
