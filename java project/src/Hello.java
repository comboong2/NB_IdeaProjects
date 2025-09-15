import java.util.Scanner;

public class Hello {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cnt =0;
        boolean bl;
        int[] a = new int[10];

        for (int i =0;i<10;i++){
            a[i]= sc.nextInt()%42;
        }
        for (int i=0;i<10;i++){
            bl=false;
            for (int j=i+1;j<10;j++) {
                if (a[i] == a[j]) {
                    bl=true;
                    break;
                }
            }
            if (bl==false)  cnt++;
        }

        System.out.println(cnt);


        sc.close();

    }
}
