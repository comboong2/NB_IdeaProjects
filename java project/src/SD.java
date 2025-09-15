import java.util.Scanner;
public class SD {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Input number?" );
            int tmp =sc.nextInt();
            if(tmp!=-1) {
                int max = tmp;
                int min = max;
                int i = 1;
                int sum = max;
                double avg = 0;
                while (true) {
                    System.out.print("Input number?");
                    int input = sc.nextInt();
                    if (input != -1) {
                        i++;
                        if (min >= input) min = input;
                        if (max <= input) max = input;
                    } else {
                        System.out.println(i);
                        System.out.println(sum);
                        avg = (double)sum / i;
                        System.out.print("최솟값 : " + min + "\n최댓값 : " + max + "\n평균값 : " + avg);
                        break;
                    }
                    sum += input;
                }
            }
        }
    }