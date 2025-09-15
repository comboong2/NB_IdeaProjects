package Simple_rectangle_application;

public class Rectangle {
    int width;
    int height;
    private int x;  //(x,y) 왼쪽 아래 점
    private int y;

    public Rectangle(int width, int height, int x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }

    public void toStringLocation() {
        System.out.println("("+x+", "+y+")");
    }

    public int getArea(){
        return width*height;
    }
    
    public int getCommonArea(Rectangle rect){
        int leftSide;
        int rightSide;
        int upperSide;
        int lowerSide;
        if (x< rect.x+rect.width&&x+width> rect.x&&y+height>rect.y&&y<rect.y+rect.height) {
            if (x > rect.x)
                leftSide = x;
            else
                leftSide = rect.x;
            if (x + width > rect.x + rect.width)
                rightSide = rect.x + rect.width;
            else
                rightSide = x + width;
            if (y + height > rect.y + rect.height)
                upperSide = rect.y + height;
            else
                upperSide = y + height;
            if (y > rect.y)
                lowerSide = y;
            else
                lowerSide = rect.y;
            return (rightSide - leftSide) * (upperSide - lowerSide);
        }
        else
            System.out.println("겹치는 넓이가 없습니다.");
            return 0;
    }

}
