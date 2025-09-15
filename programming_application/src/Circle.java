public class Circle implements diagram {
   private double radius;
   private double area;
   private static final double PI=3.14;
   private double perimeter;

   public double getPerimeter() {
      return perimeter;
   }

   public double getRadius() {
      return radius;
   }

   public void setRadius(int radius) {
      this.radius = radius;
   }

   public double getArea() {
         return area;
   }

   public void Area(){
      area=radius*radius*PI;
   }

   public void Perimeter(){
      perimeter=2*radius*PI;
   }

   public Circle() {
      this.radius = 0.0;
   }
}