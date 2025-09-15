package Simple_bank_application;

public class Account {
    private int accNum;
    private int balance;

    public int getAccNum() {
        return accNum;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
    		balance += amount;
    }

    public void withdraw(int amount) {
    		balance -= amount;
    }

    public void transfer(Account obj, int amount) {
        if (obj.accNum != accNum) {
            obj.deposit(amount);
            balance -= amount;
        }
        else
            System.out.println("동일한 계좌입니다.");
    }
}
