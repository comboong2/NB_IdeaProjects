package Simple_rectangle_application;

public class ComparableRectangle extends Rectangle implements Comparable<Rectangle> {
	ComparableRectangle(int width, int height, int x, int y) {
		super(width,height,x,y);
	}

	public int compareTo(Rectangle rect) {
		if (getArea() < rect.getArea())
            return -1;
		else if (getArea() == rect.getArea())
            return 0;
		else
			return 1;
	}

}