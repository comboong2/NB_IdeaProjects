import java.util.Scanner;

public class Fibo2 {
public static void Fibo(int N){
        long val1=0;
        long val2=1;
        long sum=0;
    for(int i=2; i<N; i++) {
        sum = val1 + val2;
        val1 = val2;
        val2 = sum;
    }
    System.out.println(sum);
    }
}