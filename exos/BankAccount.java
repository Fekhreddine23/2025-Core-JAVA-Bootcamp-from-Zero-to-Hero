package exos;

public class BankAccount {
    private String id;
    private double balance;
    private int transactions;
    
    public BankAccount(String id) {
        this.id = id;
        this.balance = 0.0;
        this.transactions = 0;
    }
    
    public BankAccount(String id, double initialBalance) {
        this.id = id;
        this.balance = initialBalance;
        this.transactions = 0;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getID() {
        return id;
    }
    
    public int getTransactions() {
        return transactions;
    }
    
    public void deposit(double amount) {
        if (amount > 0 && amount <= 500) {
            balance += amount;
            transactions++;
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            transactions++;
        }
    }
    
    public boolean transactionFee(double fee) {
        double totalFee = 0.0;
        for (int i = 1; i <= this.transactions; i++) {
            totalFee += i * fee;
        }
        
        if (this.balance > totalFee) {
            this.balance -= totalFee;
            return true;
        } else {
            this.balance = 0.0;
            return false;
        }
    }
    
    public static void main(String[] args) {
        BankAccount savings = new BankAccount("Jimmy");
        savings.deposit(10.00);
        savings.deposit(50.00);
        savings.deposit(10.00);
        savings.deposit(70.00);
        
        System.out.println("Balance initiale: " + savings.getBalance()); // 140.00
        System.out.println("Nombre de transactions: " + savings.getTransactions()); // 4
        
        System.out.println(savings.transactionFee(5.00)); // true (balance devient 90.00)
        System.out.println("Nouveau solde: " + savings.getBalance()); // 90.00
        
        System.out.println(savings.transactionFee(10.00)); // false (balance devient 0.00)
        System.out.println("Solde final: " + savings.getBalance()); // 0.00
    }
}