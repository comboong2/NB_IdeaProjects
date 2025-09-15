import java.util.Arrays;
import java.util.Scanner;

public class pj {
    public static void main(String[] args) {
        int[] a = new int[]{6, 5, 3, 1, 8, 7, 2, 4};
        System.out.println("Original = " + Arrays.toString(a));
        insertionSort(a);
    }

    public static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int t = a[i];
            int j = i - 1;
            while (j >= 0 && t < a[j]) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = t;
        }
        System.out.println("  Result = " + Arrays.toString(a));
    }
}