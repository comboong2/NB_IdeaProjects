import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class FileInput3 {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		String 	name;
		int 	age, ageSum=0, count=0;
		float 	height, heightSum=0.0F;

		Scanner s = new Scanner(new File("C:\\Users\\KMH\\IdeaProjects\\programming_application\\src\\p3.in")); // file input

		while (s.hasNext()) {
			name = s.next();	age = s.nextInt();  height = s.nextFloat();
			ageSum += age; heightSum += height;
			count++;
			System.out.printf("%5s%5d%10.1f\n", name, age, height);
		}

		System.out.println();
		System.out.println("total number: " + count);
		System.out.println("average age: " + ageSum/count);
		System.out.printf("average height: %10.3f", heightSum/count);
	}
}