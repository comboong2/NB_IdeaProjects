import java.util.Scanner;

public class FIbonacci_Test {
    public static void main(String[] args) {

    		Scanner sc = new Scanner(System.in);
    		System.out.print("숫자를 넣어주세요: ");
    		int N = sc.nextInt();

            Fibonacci.Fibo(0,1,N);

    	}
}
