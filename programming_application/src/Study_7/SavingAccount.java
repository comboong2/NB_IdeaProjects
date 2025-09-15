package Study_7;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SavingAccount extends Account {
    private Date contract_date;
    private int contract_date_day;
    private Date due_date;
    private Date now_date;
    private int now_day;
    private int month_payment;
    private static double interestRate;
    Date now = new Date();

    SimpleDateFormat dtFormat = new SimpleDateFormat("yyyyMMdd");
    SimpleDateFormat newDtFormat = new SimpleDateFormat("yyyy-MM-dd");


    public SavingAccount(String contract_date, String due_date, int month_payment, double interestRate){
     super(month_payment);
     try {
         this.contract_date = dtFormat.parse(contract_date);
         this.due_date = dtFormat.parse(due_date);
     } catch (ParseException e) {
         e.printStackTrace();
     }
        SavingAccount.interestRate =interestRate;
     contract_date_day= Integer.parseInt(contract_date.toString().substring(6));
    }

    public int getContract_date_day() {
        return contract_date_day;
    }

    public static void setInterestRate(double newRate) {
        interestRate = newRate;
    }
    public static double getInterestRate() {
        return interestRate;
    }
    public double withdraw (double amount, String now_date) {
        try {
            this.now_date = dtFormat.parse(now_date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        now_day = Integer.parseInt(now_date.toString().substring(6));
        if (now_day == contract_date_day) {
            if (balance >= amount)
                balance -= amount;
            else
                amount = 0;
        }
        return amount;
    }

    public void addInterest() {
        double interest = balance * interestRate; //balance * getInterestRate()
      balance += interest;
    }

    public int getBalance() {
        return balance;
    }

    public static void showBalance
            (
                    SavingAccount account
            ) {
        System.out.print(account.getBalance());
    }
}
class test {
    public static void main(String[] args) {

        SavingAccount sa = new SavingAccount("20221006","20231014",5000,1.5);
        System.out.println(sa.getContract_date_day());
    }
}