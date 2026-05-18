class BankAccount {
    String depositorName;
    int accountNumber;
    double balance;

    void createAccount(String name, int accNo, double bal) {
        depositorName = name;
        accountNumber = accNo;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }

    void display() {
        System.out.println("Name: " + depositorName);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b = new BankAccount();

        b.createAccount("Paras", 1001, 5000);

        b.deposit(2000);
        b.withdraw(1000);

        b.display();
    }
}