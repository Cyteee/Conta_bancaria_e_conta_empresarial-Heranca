package entities;

public class Account {

    private Integer number;
    private String holder;
    protected double balance;

    public Account() {
    }

    public Account(Integer number, String holder, double balance) {
        this.number = number;
        this.holder = holder;
        this.balance = balance;
    }

    public Integer getNumber() {
        return number;
    }

    public Account setNumber(Integer number) {
        this.number = number;
        return this;
    }

    public String getHolder() {
        return holder;
    }

    public Account setHolder(String holder) {
        this.holder = holder;
        return this;
    }

    public double getBalance() {
        return balance;
    }

    public void withDraw(double amount){
        balance -= amount;
    }

    public void deposit(double amount){
        balance += amount;
    }


}
