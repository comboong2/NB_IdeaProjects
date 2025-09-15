        public class Square implements diagram {
            private double side;
            private double area;
            private double perimeter;

            public double getPerimeter() {
                return perimeter;
            }

            public double getSide() {
                return side;
            }
            public double getArea() {
                      return area;
                  }

            public void setSide(double side) {
                this.side = side;
            }

            public void Area(){
                area=side*side;
            }

            public void Perimeter() {
                perimeter=4*side;
            }

            public Square(double side) {
                 this.side = side;
             }
        }