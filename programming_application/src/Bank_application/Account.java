package Bank_application;

public class Account {
    private String CustomerName;
    private String accountNum;
    private long balance;
    private Transaction[] transactions;
    private int totalTrans;

    // 거래내역 참조변수

    public Account() {
        // 빈 계좌 개설
    }

    public Account(String name, String num) {
        CustomerName = name;
        accountNum = num;
        // 새로운 계좌 생성

        transactions = new Transaction[20];
    }

    public void deposit(long money) {
        balance += money; // 예금
        transactions[totalTrans++] = new Transaction("입금", money);
        // 예외처리 안함

        System.out.println("계좌에 " + money + "원이 입금되었습니다.");
    }

    ;

    public void withdraw(long money) {
        if (money > balance) {
            System.out.println("잔액이 부족하여 출금할 수 없습니다.");
            return;
        } else {
            balance -= money; // 인출
            transactions[totalTrans++] = new Transaction("출금", money);
            // 예외처리 안함

            System.out.println("계좌에서 " + money + "원이 출금되었습니다.");

        }
    }

    ;

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public String getAccountNum() {
        return accountNum;
    }

    public void setAccountNum(String accountNum) {
        this.accountNum = accountNum;
    }

    public long getBalance() {
        return balance;
    }

    public void setBalance(long balance) {
        this.balance = balance;
    }

    public Transaction[] getTransaction() {
        return transactions;
    }

    public int getTotalTrans() {
        return totalTrans;
    }

    public void setTotalTrans(int totalTrans) {
        this.totalTrans = totalTrans;
    }

    public String toString() {
        return CustomerName;
    }
}
