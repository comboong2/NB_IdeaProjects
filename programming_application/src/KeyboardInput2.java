import java.util.Scanner;

public class KeyboardInput2 {
    public static void main(String[] args) {
        int x, sum = 0;

        Scanner sc = new Scanner(System.in);
        while (sc.hasNextInt()) { // end-of-file check
            sum = sum + sc.nextInt();
        }

        System.out.println(sum);
    }
}