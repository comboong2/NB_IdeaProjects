import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int m;
        if (a == b && b == c) {
            m=10000+a*1000;
        }
        else{
            if (a==b){
                m=1000+a*100;
            }
            else if (a==c){
                m=1000+a*100;
            }
            else if (b==c){
                m=1000+b*100;
            }
            else{
                if (a > b) {
                    if (a>c)
                        m=a*100;
                    else
                        m=c*100;
                }
                else{
                    if (b>c)
                        m=b*100;
                    else
                        m=c*100;
                }
            }
        }
        System.out.println(m);
    }
}