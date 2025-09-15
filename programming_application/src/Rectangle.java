public class Rectangle implements diagram{
   private double height;
   private double width;
   private double area;
   private double perimeter;

   public double getPerimeter() {
      return perimeter;
   }

   public double getHeight() {
      return height;
   }

   public void setHeight(int height) {
      this.height = height;
   }

   public double getWidth() {
      return width;
   }
   public double getArea() {
         return area;
   }

   public void setWidth(int width) {
      this.width = width;
   }

   public void Area(){
      area=height*width;
   }

   public void Perimeter() {
      perimeter=2*(height+width);
   }

   public Rectangle(double height, double width) {
      this.height = height;
      this.width = width;
   }
}