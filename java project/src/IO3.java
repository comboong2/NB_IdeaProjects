import java.io.PrintStream;
import java.util.Scanner;
import java.io.File; 
import java.io.IOException;

public class IO3 {
	public static void main(String[] args) throws IOException {

		Scanner s = new Scanner(new File("C:\\IO3.txt")); // (cf)

		String name 	= s.next();
		int age 		= s.nextInt();
		char gender 	= s.next().charAt(0);
		boolean truth	= s.nextBoolean();

		PrintStream outputFile = new PrintStream("IO4.txt");
		outputFile.printf("My name is %s(%c), age is %d.\n", name, gender, age);
		outputFile.printf("This statement is %b.\n", truth);
	}
}