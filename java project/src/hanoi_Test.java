import java.util.Scanner;

public class hanoi_Test {
    public static void main(String[] args) {
    		Scanner sc = new Scanner(System.in);
    		int num;
    		num=sc.nextInt();
    		hanoi.Hanoi(1,2,3,num);
    	}
}