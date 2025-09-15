package num3;

public class MatrixTest {
   public static void main(String[] args) {
      Matrix m1 = new Matrix(), m2 = new Matrix();
      m1.setData(new int[][] { { 1, 2, 3 }, { 4, 5, 6 }});
      m2.setData(new int[][] { { 1, -2, -3 }, { 4, 5, 6 }});

      Matrix m3 = m1.add(m2);
      System.out.println("두 행렬의 합");
      display(m3.getMatrix());
      m3 = m1.substract(m2);
      System.out.println("두 행렬의 차");
      display(m3.getMatrix());
      m3 = m1.transpose();
      System.out.println("m1 행렬의 전치");
      display(m3.getMatrix());
      m3 = m1.multiply(m2);
      System.out.println("두 행렬의 곱");
      display(m3.getMatrix());
   }

   private static void display (int[][] matrix) {
      for(int i=0; i< matrix.length; i++) {
         for(int j =0; j<matrix.length; j++) {
            System.out.print(matrix[i][j]+" ");
         }
         System.out.println();
      }
   }
}


