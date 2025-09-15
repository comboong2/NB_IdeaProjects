/*
package Bank_application;

public class AccountWithTransactions extends bank_application.Account {
    private TreeSet<Record> transactions = new TreeSet<>(new RecordComparator()); // 추가

    	public AccountWithTransactions(int amount) { 	// 생성자 작성
    		super(amount); 				// 슈퍼클래스 생성자 Account(int) 호출
    	}

    	@override
    	public withdraw(int amount) { 			// 상속한 withdraw 재정의
    		super.withdraw(amount); 			// 재정의된 슈퍼클래스 widraw 호출
    		transactions.add(new Record(”출금”, new Date(), amount);
    	}
    	...
    }*/
