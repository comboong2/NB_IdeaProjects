import java.util.Scanner;

public class hanoi {
	public static void Hanoi(int from, int m, int to, int num){
		if (num==0)
			return;
		Hanoi(from,to,m,num-1);
		System.out.printf("%d : %d -> %d\n", num,from,to);
		Hanoi(m,from,to,num-1);
	}
}