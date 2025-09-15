import java.io.IOException;
import java.util.Scanner;

public class 실습 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        int age = sc.nextInt();
        char gender = sc.next().charAt(0);
        boolean truth = sc.nextBoolean();

        System.out.println(
                "내 이름은 "+name+"("+gender+")"+", 나이는 "+age + ", \n"
                +"상태는 "+truth+"."
        );
    }
}
