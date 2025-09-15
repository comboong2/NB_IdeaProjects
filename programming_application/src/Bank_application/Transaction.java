package Bank_application;

import java.util.Calendar;

public class Transaction {
	private String transactionDate; // 거래일자
	private String transactionTime; // 거래시간
	private String transType; // 입금 or 출금
	private long amount; // 거래금액

	Transaction(String type, long money){
		Calendar c = Calendar.getInstance();
		transactionDate = c.get(Calendar.YEAR)+"-"+c.get(Calendar.MONTH)+"-"+c.get(Calendar.DATE);
		transactionTime = c.get(Calendar.HOUR)+"시 "+c.get(Calendar.MINUTE)+"분 "+c.get(Calendar.SECOND)+"초";
		transType = type; //거래종류
		amount = money; //거래량
		// 시간 생략
	}

	public String toString() {
		return transType;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getTransactionTime() {
		return transactionTime;
	}

	public void setTransactionTime(String transactionTime) {
		this.transactionTime = transactionTime;
	}

	public String getTransType() {
		return transType;
	}

	public void setTransType(String transType) {
		this.transType = transType;
	}

	public long getAmount() {
		return amount;
	}

	public void setAmount(long amount) {
		this.amount = amount;
	}

}