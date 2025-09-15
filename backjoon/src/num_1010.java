import java.util.Scanner;

public class num_1010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T =sc.nextInt();
        long tmp1 =1;
        long tmp2 =1;
        for (int i=0;i<T;i++){
            int M =sc.nextInt();
            int N =sc.nextInt();
            for (int j=M+1;j<=N;j++){
                tmp1*=j;
            }
            for (int k=1;k<=N-M;k++){
                tmp2*=k;
            }
            System.out.println(tmp1/tmp2);
        }
    }
}
//오버플로우 발생