import java.util.Scanner;

public class Fibonacci {
	static int cnt=2;
	public static void Fibo(long val1, long val2,int n) {
		long val3 = val1 + val2;
		cnt ++;

		if(cnt == n)
		{
			System.out.print(val3);
			return;
		}

		Fibo(val2, val3, n);
	}
}