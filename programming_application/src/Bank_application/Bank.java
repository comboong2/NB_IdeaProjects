package Bank_application;

public class Bank {

	private Account accounts[];
	private int totalAccount;

	Bank(String str, int num) {
		System.out.println("안녕하세요. " + str + " 은행입니다. 무엇을 도와드릴까?");
		accounts = new Account[num];
	}

	public void addAccount(String name, String accountNum) {
		if (accounts.length < totalAccount) {
			// 배열 크기를 2배로 재생성
			System.out.println("미구현");
		} else{
			accounts[totalAccount++] = new Account(name, accountNum);
			//배열 크기를 넘지 않는 경우 객체를 할당하고 전체 계좌 카운터를 증가시킴.
		}
	};

	// 계좌번호로 찾기
	public Account findAccount(String account) {
		for (int i = 0; i < totalAccount; i++) {
			if (account.equals(accounts[i].getAccountNum())) {
				//인자 account와 같은 문자열을 가지는 경우
				return accounts[i];
			}
		}
		return null;
	};

	// 계좌 소유주명으로 찾기
	public Account findAccountByName(String name) {
		for (int i = 0; i < totalAccount; i++) {
			// if (accounts[i].getCustomerName() == name)
			if (name.equals(accounts[i].getCustomerName())){
				//인자 account와 같은 문자열을 가지는 경우
				return accounts[i];
			}
		}
		return null;
	};

	public Account[] getAccounts() {
		return accounts;
	};

	public int getTotalAccount() {
		return totalAccount;
	};
}