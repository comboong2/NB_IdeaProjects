/*
package Study_6;

import java.util.*;

class Account {
	String name;
	int balance;

	Account(String name, int balance) {
		this.name = name;
		this.balance = balance;
	}
}


class AccountComparator implements Comparator<Account> {
  	public int compare(Account acc1, Account acc2) {
		int balance1 = acc1.balance;
		int balance2 = acc2.balance;

		if (balance1 < balance2) return -1;
		else if (balance1 == balance2) return 0;
		else
			return 1;
	}
}



public class ObjComparision4 {
	public static void main(String[] args) {

		Set<Account> set = new TreeSet<>(new AccountComparator());

		set.add(new Account("김", 1000));
		set.add(new Account("이", 500));
		set.add(new Account("박", 2000));
		set.add(new Account("장", 300));

		for (Account element: set)
		 	System.out.println("[" + element.name + ", " + element.balance + "]");
	 }
}
*/
