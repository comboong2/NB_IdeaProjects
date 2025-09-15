package Study_7;

public class MinusAccount extends Account {
    private int creditLine;                // 멤버 변수 추가

    public MinusAccount(int amount, int creditLine) {    // 생성자 작성
        super(amount);                // 슈퍼클래스 생성자 Account(int) 호출
        this.creditLine = creditLine;
    }

    @Override
    public int withdraw(int amount) {            // 상속한 withdraw 재정의
        if (balance + creditLine >= amount)
            balance -= amount;
        return amount;
    }
}