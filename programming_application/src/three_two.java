import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class three_two {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("인원수를 입력하시오: ");
        int count = sc.nextInt(), MaxScore = 0, MinScore = 100;
        double sum = 0;
        int cnt = 0;
        Integer[] score = new Integer[count];
        int[] grade = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        System.out.println("성적을 입력하시오: ");
        for (int i = 0; i < count; i++) {
            score[i] = sc.nextInt();
            if (MaxScore < score[i]) MaxScore = score[i];
            if (MinScore > score[i]) MinScore = score[i];
            sum += score[i];
            if (score[i] <= 100 && score[i] >= 90) grade[0]++;
            else if (score[i] >= 80) grade[1]++;
            else if (score[i] >= 70) grade[2]++;
            else if (score[i] >= 60) grade[3]++;
            else if (score[i] >= 50) grade[4]++;
            else if (score[i] >= 40) grade[5]++;
            else if (score[i] >= 30) grade[6]++;
            else if (score[i] >= 20) grade[7]++;
            else if (score[i] >= 10) grade[8]++;
            else grade[9]++;
        }
        double avg = sum / count;
        for (int i = 1; i <= grade.length; i++) {
            System.out.println(i + "등급 인원: " + grade[i - 1]);
        }
        for (int i = 0; i < score.length; i++) {
            if (avg <= score[i]) cnt++;
        }
        Arrays.sort(score, Collections.reverseOrder());
        for (int i : score) {
            System.out.print("[" + i + "]");
        }
        System.out.println();
        System.out.println("평균 : " + avg + "  최댓값 : " + MaxScore + "  최솟값 : " + MinScore);
        System.out.println("평균 이상 인원 :" + cnt);
        System.out.println("평균 이하 인원 :" + (count - cnt));
    }
}