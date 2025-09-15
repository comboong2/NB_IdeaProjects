package num3;

public class Matrix {

   private int[][] matrix;

   public void setData(int[][] tmp) {
      int row = tmp.length;
      int col = tmp[0].length;
      matrix = new int [row][col];

      for (int i = 0; i < row; i++) {
         for (int j = 0; j < col; j++) {
            matrix[i][j] = tmp[i][j];

         }
      }
   }
   public int[][] getMatrix() {
      int[][] tmp = new int[3][3];
      for (int i = 0; i < this.matrix.length; i++) {
         for (int j = 0; j < this.matrix[i].length; j++) {
            tmp[i][j] = this.matrix[i][j];
         }
      }
      return tmp;
   }

   public Matrix add(Matrix matrix) {
      Matrix tmpMatrix = new Matrix();
      tmpMatrix.matrix= new int[this.matrix.length][this.matrix[0].length];
      for (int i = 0; i < this.matrix.length; i++) {
         for (int j = 0; j < this.matrix[i].length; j++) {
            tmpMatrix.matrix[i][j] = this.matrix[i][j] + matrix.matrix[i][j];

         }
      }
      return tmpMatrix;
   }
   public Matrix substract(Matrix matrix) {
      Matrix tmpMatrix = new Matrix();
      tmpMatrix.matrix= new int[this.matrix.length][this.matrix[0].length];
      for (int i = 0; i < this.matrix.length; i++) {
         for (int j = 0; j < this.matrix[i].length; j++) {
            tmpMatrix.matrix[i][j] = this.matrix[i][j] - matrix.matrix[i][j];
         }
      }
      return tmpMatrix;
   }

   public Matrix multiply(Matrix other) {
      Matrix tmp = new Matrix();
      int sum;
      for (int i = 0; i < this.matrix.length; i++) {
         for (int j = 0; j < this.matrix[i].length; j++) {
            sum = 0;
            for (int k = 0; k < 3; k++) {
               sum += this.matrix[i][k] * other.matrix[k][j];
            }
            tmp.matrix[i][j] = sum;
         }
      }
      return tmp;
   }

   public Matrix transpose() {
      Matrix tmpMatrix = new Matrix();
      tmpMatrix.matrix= new int[this.matrix[0].length][this.matrix.length];
      for (int i = 0; i < this.matrix.length; i++) {
         for (int j = 0; j < this.matrix[i].length; j++) {
            tmpMatrix.matrix[j][i] = this.matrix[i][j];
         }
      }
      return tmpMatrix;
   }
}