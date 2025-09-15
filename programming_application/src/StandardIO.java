import java.util.Scanner;

public class StandardIO {
	public static void main(String[] args) {
		String name;
		int age;

		Scanner sc = new Scanner(System.in); // standard input

		name = sc.next();
		age = sc.nextInt();

		System.out.printf("이름은 %s, 나이는 %d\n", name, age); // standard output
	}
}