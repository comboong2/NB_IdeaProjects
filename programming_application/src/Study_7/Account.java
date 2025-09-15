package Study_7;

public class Account {
    protected int accNum, balance;

    public Account(int amount) {
        balance = amount;
    }

    public int getBalance() {
        return balance;
    }

    public int getAccNum() {
        return accNum;
    }

    void deposit(int amount) { //입금
        balance += amount;
    }

    int withdraw(int amount) throws Exception { //출금
        if (balance < amount)
            throw new Exception("잔액이 부족합니다");
        balance -= amount;
        return amount;
    }


}