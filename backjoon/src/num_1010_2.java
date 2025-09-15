import java.util.Scanner;

public class num_1010_2 {
    static int factorial(int N){
        if (N<=1)
            return 1;
        return N*factorial(N-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T=sc.nextInt();
        for (int i=0;i<T;i++) {
            int r = sc.nextInt();
            int n = sc.nextInt();
            System.out.println(factorial(n)/factorial(n-r)/factorial(r));
        }
    }
}
