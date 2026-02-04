package Assignment_2;

public class Rectangle extends AbstractShape implements CollisionDetector{ 
	
	private Point left; //left is top-left
	private Point right; //right is bottom-right
	private Point top; //top is top-right
	private Point bottom; //bottom is bottom-left
	static int numberOfInstances;

/*
 Rectangle(Point left, Point right,Point top,Point bottom) throws ShapeArgumentException{
		try {
			if (!check_corners(left,right,top,bottom)) {
				throw new ShapeArgumentException("ShapeArgumentException in constructing " + "Rectangle");
			}
			this.left = left;
			this.right = right;
			this.top = top;
			this.bottom = bottom;
		
			numberOfInstances++;
		}catch(ShapeArgumentException e) {
			//System.out.println(e.getMessage());	
			System.out.println("ShapeArgumentException in constructing " + "Circle");
		}
	}	
 */
	
	
	Rectangle(Point left, Point right,Point top,Point bottom){
		try {
			if (!check_corners(left,right,top,bottom)) {
				throw new ShapeArgumentException("left >= right or top >= bottom");
			}
			this.left = left;
			this.right = right;
			this.top = top;
			this.bottom = bottom;
		
			numberOfInstances++;
		}catch(ShapeArgumentException e) {
			//System.out.println(e.getMessage());	
			System.out.println("ShapeArgumentException in constructing " + "Rectangle" + ": " + e.getMessage());
		}
	}
	
	private boolean check_corners(Point left, Point right,Point top,Point bottom) {
		if (left.getX() < right.getX() && left.getY() > right.getY()) {
			if (top.getX() > bottom.getX() && top.getY() > bottom.getY()) {
				return true;
			}
		}
		return false;
	}
	
	
	public Point getLeft() {
		return this.left;
	}
	
	public Point getRight() {
		return this.right;
	}
	
	public Point getTop() {
		return this.top;
	}
	
	public Point getBottom() {
		return this.bottom;
	}
	
	static int getNumOfInstances() {
		return numberOfInstances;
	}
	
	public  boolean intersects(Point point) {
		return point.intersects(this);
	}
	
	public boolean intersects(LineSeg lineseg) {
		return lineseg.intersects(this);
	}
	
	public boolean intersects(Circle circle) {
		return circle.intersects(this);
	}
	
	public boolean intersects(Rectangle rectangle) {
		
		float rect_xmin = this.getBottom().getX();
		float rect_xmax = this.getTop().getX();
		float rect_ymin = this.getBottom().getY();
		float rect_ymax = this.getTop().getY();
		
		float rect_xmin2 = rectangle.getBottom().getX();
		float rect_xmax2 = rectangle.getTop().getX();
		float rect_ymin2 = rectangle.getBottom().getY();
		float rect_ymax2 = rectangle.getTop().getY();
		
		//if need be change <= to < if touching is considered an intersection
		if ( ( rect_xmax < rect_xmin2 ) || ( rect_xmax2 < rect_xmin ) || ( rect_ymax < rect_ymin2 ) || ( rect_ymax2 < rect_ymin )  ) {
			return false;
		}
		
		return true;
				
				
	}

}
