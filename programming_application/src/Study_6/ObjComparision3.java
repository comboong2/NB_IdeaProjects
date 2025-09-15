package Study_6;

class Account {
	String name;
	int balance;

	Account(String name, int balance) {
		this.name = name;
		this.balance = balance;
	}
}

class ComparableAccount extends Account implements Comparable<Account> {
	ComparableAccount(String name, int balance) {
		super(name, balance);
	}

	public int compareTo(Account acc) {
		if (balance < acc.balance) return -1;
		else if (balance == acc.balance) return 0;
		else
			return 1;
	}

}


public class ObjComparision3 {
	public static void main(String... args) {

		ComparableAccount acc1 = new ComparableAccount("홍", 100);

		ComparableAccount acc2 = new ComparableAccount("김", 100);
		ComparableAccount acc3 = new ComparableAccount("박", 200);
		ComparableAccount acc4 = new ComparableAccount("장", 50);

		System.out.println("acc1 is compared to acc2 ? " + acc1.compareTo(acc2));
		System.out.println("acc1 is compared to acc3 ? " + acc1.compareTo(acc3));
		System.out.println("acc1 is compared to acc4 ? " + acc1.compareTo(acc4));
	}
}
