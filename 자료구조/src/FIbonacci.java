import java.awt.print.Printable;
import java.util.Scanner;

public class FIbonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("원하는 자리를 입력하시오: ");
        int num = sc.nextInt();
        System.out.print(Fibo(0,1,num));
    }
    static int count = 2;
    public static int Fibo(int valA, int valB, int pos)
    {
       int valC = valA + valB;
       if(pos == count)
           return valC;
       else{
           count++;
           return Fibo(valB,valC,pos);
       }
    }
}


