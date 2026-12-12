public class BankAccount {
    private String owner;
    private double balance;
    private double amount;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getAmount() {
        return balance;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void deposit(double amount){
        balance += amount;
    }

    public void withdraw(double amount){
        if(balance >= amount) System.out.println(balance -= amount);
        else System.out.println("Insufficient balance!");
    }

    public String displayBalance(){
        return "User " + getOwner() + " " + balance;
    }
}
