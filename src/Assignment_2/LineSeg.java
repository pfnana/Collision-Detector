package Assignment_2;

public class LineSeg extends AbstractShape implements CollisionDetector{
	
	private Point begin;
	private Point end;
	
	LineSeg(Point begin,Point end){
		try {
		if (begin.getX() == end.getX() && begin.getY() == end.getY()) {
			throw new ShapeArgumentException("Points cannot be the same.");
		}
		this.begin = begin;
		this.end = end;
		
		numberOfInstances++;  //fix
		}catch(ShapeArgumentException e) {
			//System.out.println(e.getMessage());	
			System.out.println("ShapeArgumentException in constructing " + "Line Segment" + ": " + e.getMessage());
		}
		
	}
	
	/*private boolean check_points(Point a,Point b) {
		if (a.getX() == b.getX() && a.getY() == b.getY() ) {
			return true;
		}
		return false;
	} 
	*/
	
	
	public Point getBegin(){
		return this.begin;
	}
	
	public Point getEnd() {
		return this.end;
	}
	  
	static int getNumOfInstances() {
		return numberOfInstances;
	}
	
	
	public  boolean intersects(Point point) {
		return point.intersects(this); //implementation in point class
	}
	
	//helper method for lineseg 
	private float cross_product(Point a, Point b){
		return ( a.getX() * b.getY() ) - ( a.getY() * b.getX() );
	}
	
	
	public boolean intersects(LineSeg lineseg) {
		
		float begin_x = this.getBegin().getX();
		float begin_y = this.getBegin().getY();
		float end_x = this.getEnd().getX();
		float end_y = this.getEnd().getY();
		
		float begin_x2 = lineseg.getBegin().getX();
		float begin_y2 = lineseg.getBegin().getY();
		float end_x2 = lineseg.getEnd().getX();
		float end_y2 = lineseg.getEnd().getY();
		
		//AB is the first line segment
		//CD is the second line segment
		
		
		Point AB = new Point( end_x - begin_x, end_y - begin_y );
		Point CD = new Point( end_x2 - begin_x2, end_y2 - begin_y2 );
		Point AC = new Point( begin_x2 - begin_x, begin_y2 - begin_y );
		
		float denominator = cross_product(AB, CD);
		
		if (denominator == 0) {
			return false;
		}
		
		float t = cross_product(AC, CD) / denominator;
		float u = cross_product(AC, AB) / denominator;
		
		return (0 <= t && t <= 1) && (0 <= u && u <= 1);
		
		
	}
	
	public boolean intersects(Circle circle) {
		
		float begin_x = this.getBegin().getX();
		float begin_y = this.getBegin().getY();
		float end_x = this.getEnd().getX();
		float end_y = this.getEnd().getY();
		float center_x = circle.getCenter().getX();
		float center_y = circle.getCenter().getY();
		float radius = circle.getRadius();
		
		float dx = end_x - begin_x;
		float dy = end_y - begin_y;
		
		float fx = center_x - begin_x;
		float fy = center_y - begin_y;
		
		float pf = (( fx * dx) + (fy * dy) ) / ( (dx * dx) + (dy * dy) );
		
		pf = Math.max(0,  Math.min(1, pf));
		
		float close_x = begin_x + ( pf * dx );
		float close_y = begin_y + ( pf * dy );
		
		float distance_squared = ( ( (close_x - center_x) * (close_x - center_x) ) + ( (close_y - center_y) * (close_y - center_y) ) );
		
		return distance_squared <= (radius * radius);  //adjust this if the line segment touching the border of the circle must be true
		
	}
	
	private boolean pointInRect(Point point,Rectangle rect) {
		
		float point_x = point.getX();
		float point_y = point.getY();
		
		float rect_xmin = rect.getBottom().getX();
		float rect_xmax = rect.getTop().getX();
		float rect_ymin = rect.getBottom().getY();
		float rect_ymax = rect.getTop().getY();
		
		return point_x >= rect_xmin && point_x <= rect_xmax && point_y >= rect_ymin && point_y <= rect_ymax;
		
		
		
	}
	
	public boolean intersects(Rectangle rectangle) {
		Point bottom_left = rectangle.getBottom();
		Point top_left = rectangle.getLeft();
		Point top_right = rectangle.getTop();
		Point bottom_right = rectangle.getRight();
		
		Point lineseg_begin = this.getBegin();
		Point lineseg_end = this.getEnd();
		
		//First case- Line intersecting with Rectangle's edges
		//Sides of rectangle
		LineSeg top = new LineSeg(top_left,top_right);
		LineSeg right = new LineSeg(top_right,bottom_right);
		LineSeg bottom = new LineSeg(bottom_left,bottom_right);
		LineSeg left = new LineSeg(top_left,bottom_left);
		//creates new linsegs which add to the count
		if ( this.intersects(top) || this.intersects(right) || this.intersects(bottom) || this.intersects(left) ) {
			return true;
		}
	
		
		//Second case- The line segment is in the rectangle.
		//We create a private helper function to check if  single point is inside the rectangle
		return pointInRect(lineseg_begin,rectangle) && pointInRect(lineseg_end,rectangle);
		
		
	}
}
