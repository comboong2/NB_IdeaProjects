import java.util.Scanner;
public class test_program {
	   public static void main(String[] args) {
	      Scanner sc = new Scanner(System.in);
	      System.out.print("Input 5 digits number > ");
	      String num = sc.nextLine();
	      barcodeGen(num);
	      sc.close();
	   }
	   static void barcodeGen(String s) {
	      String[] bar = {"||   ","   ||","  | |","  || "," |  |"," | | "," ||  ","|   |","|  | ","| |  "};
	      String bar1 = "";
	      String bar2 = "";
	      int chk = 0;
	      for(int i = 0; i < 5; i++) {
	         chk += (int)(s.charAt(i)-'0');
	      }
	      chk = chk % 10;
	      s += chk;
	      for(int i = 0; i < 6; i++) {
	         bar1 += bar[s.charAt(i)-'0'];
	         bar2 += "|||||";
	      }
	      for(int i = 0; i < 2; i++) {
	         System.out.println(bar1);
	      }
	      for(int i = 0; i < 2; i++) {
	         System.out.println(bar2);
	      }
	   }
	}