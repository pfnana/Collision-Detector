package Assignment_2;

public class Circle extends AbstractShape implements CollisionDetector{
	private Point center;
	private float radius;
	static int numberOfInstances;
	
	
	/*
	 	Circle(Point center,float radius) throws ShapeArgumentException{
		try {
			if (radius <= 0) {
				throw new ShapeArgumentException("ShapeArgumentException in constructing " + "Circle");
			}
			this.radius = radius;
			this.center = center;
			numberOfInstances++;
		}catch(ShapeArgumentException e) {
			//System.out.println(e.getMessage());	
			System.out.println("ShapeArgumentException in constructing " + "Circle");
		}
	}
	 */
	

	
	
	Circle(Point center,float radius){
		try {
			if (radius <= 0) {
				throw new ShapeArgumentException("Radius <= 0");
			}
			this.radius = radius;
			this.center = center;
			numberOfInstances++;
		}catch(ShapeArgumentException e) {
			//System.out.println(e.getMessage());	
			System.out.println("ShapeArgumentException in constructing " + "Circle" + ": " + e.getMessage());
		}
	}
	
	
	public Point getCenter(){
		return this.center;
	}
	
	public float getRadius() {
		return this.radius;
	}
	
	static int getNumOfInstances() {
		return numberOfInstances;
	}
	
	public boolean intersects(Point point) {
		return point.intersects(this);
	}
	
	public boolean intersects(LineSeg lineseg) {
		return lineseg.intersects(this);
	}
	
	public boolean intersects(Circle circle) {
		float center_x = this.getCenter().getX();
		float center_y = this.getCenter().getY();
		float radius = this.getRadius();
		
		float center_x2 = circle.getCenter().getX();
		float center_y2 = circle.getCenter().getY();
		float radius2 = circle.getRadius();
		
		float dist = (float)Math.sqrt( ( (center_x2 - center_x) * (center_x2 - center_x) ) + ( (center_y2 - center_y) * (center_y2 - center_y) ) );
		
		if ( dist < (radius + radius2) ) { 
			return true;
		}else if( dist == (radius + radius2) ){ //remove this case if circl's just touching counts
			return true;
		}else {
			return false;
		}
			
	}
	
	private boolean pointInCircle(Point point,Circle circle) { //Should I make the helper methods static
		float center_x = circle.getCenter().getX();
		float center_y = circle.getCenter().getY();
		float radius = circle.getRadius();
		
		float x = point.getX();
		float y = point.getY();
		float dist_squared = (( (x - center_x) * (x - center_x) ) + ( (y - center_y) * (y - center_y) ));
		
		return dist_squared < (radius * radius);
	}
	
		
		
	
	public boolean intersects(Rectangle rectangle) {
		float center_x = this.getCenter().getX();
		float center_y = this.getCenter().getY();
		float radius = this.getRadius();
		
		float rect_xmin = rectangle.getBottom().getX();
		float rect_xmax = rectangle.getTop().getX();
		float rect_ymin = rectangle.getBottom().getY();
		float rect_ymax = rectangle.getTop().getY();
		
		Point bottom_left = rectangle.getBottom();
		Point top_left = rectangle.getLeft();
		Point top_right = rectangle.getTop();
		Point bottom_right = rectangle.getRight();
		
		float close_x = Math.max( rect_xmin, Math.min(center_x, rect_xmax) );
		float close_y = Math.max( rect_ymin, Math.min(center_y, rect_ymax));
		
		float dist_squared = ( ( (close_x - center_x) * (close_x - center_x) ) + ( (close_y - center_y) * (close_y - center_y) ) );
		
		if (dist_squared == (radius * radius)) { //adjust this if tangency must return true
			return true;
		}
		
		if (dist_squared < (radius * radius)) {
			return true;
		}
		//Check to see if circle is in rectangle
		if ( (center_x - radius >= rect_xmin) && (center_x + radius <= rect_xmax) && ( center_y - radius >= rect_ymin ) && ( center_y + radius <= rect_ymax )) {
			return true;
		}
		//Check to see if rectangle is in circle
		if (pointInCircle(bottom_left,this) && pointInCircle(top_left,this) && pointInCircle(bottom_right,this) && pointInCircle(top_right,this)) {
			return true;
		}
		//no condition met
		return false;
	}
}
	

