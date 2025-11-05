public class BankAccounts {
    private String accountNumber;
    private double balance;
    private String accountHolderName;

    public BankAccounts(String ac, double bal, String name) {
        this.accountNumber = ac;
        this.balance = bal;
        this.accountHolderName = name;
    }

    public void deposit(double amount) {
        if (amount <= 0.0) {
            System.out.println("Invalid Amount - Please enter the Amount");
        } else {
            this.balance += amount;
            System.out.println("Successful Deposit ");
        }
    }


    public void withdraw(double amount) {
        if (amount > this.balance) {
            System.out.println("Your balance is not enough");
        } else {
            this.balance -= amount;
            System.out.println("Withdrawal Successful");
        }
    }


    public double getBalance() {
        return this.balance;
    }

    public void displayAccountInfo() {
        System.out.println("Account Holder: " + this.accountHolderName);
        System.out.println("Account Number: " + this.accountNumber);
        System.out.println("Current Balance: " + this.balance);
    }
}
