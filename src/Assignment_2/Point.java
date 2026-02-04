package Assignment_2;

public class Point extends AbstractShape implements CollisionDetector{
	
	private float x = 0;
	private float y = 0;
	static int numberOfInstances;
	
	Point(float x,float y){
		this.x = x;
		this.y = y;
		numberOfInstances++;
	}
	
	public float getX() {
		return this.x;
	}
	
	public float getY() {
		return this.y;
	}
	
	
	static int getNumOfInstances() {
		return numberOfInstances;
	}
	
	
	
	public boolean intersects(Point point) {
		return (this.x == point.getX() && this.y == point.getY());
	}
			
	
	public boolean intersects(LineSeg lineseg) {
		
		float begin_x = lineseg.getBegin().getX();
		float begin_y = lineseg.getBegin().getY();
		float end_x = lineseg.getEnd().getX();
		float end_y = lineseg.getEnd().getY();
		
		float cross_product = ( (this.x - begin_x) * (end_y - begin_y) ) - ( (this.y - begin_y) * (end_x - begin_x) );
		//If cross_product is equal to zero, you check two other conditions.
		
		if (cross_product == 0.0f) {
			boolean in_range_x = ( Math.min(begin_x, end_x) <= this.x ) && ( this.x <= Math.max(begin_x, end_x) ) ;
			boolean in_range_y = ( Math.min(begin_y, end_y) <= this.y ) && ( this.x <= Math.max(begin_y, end_y) );
			if ( in_range_x && in_range_y) {
				return true;
			}else {
				return false;
			}
		}else {
			return false;
		}
		
	}
	
	public boolean intersects(Circle circle) {
		
		float center_x = circle.getCenter().getX();
		float center_y = circle.getCenter().getY();
		float radius_squared = ( circle.getRadius() ) * ( circle.getRadius() );
		
		float center_to_point_squared = ( ( ( this.x - center_x ) * ( this.x - center_x ) ) + ( ( this.y - center_y ) * ( this.y - center_y ) ) );
		
		//Check to see if point is greater than, less than or equal to the radius
		if ( center_to_point_squared <= radius_squared) {
			return true;
		}else {  //add == "else if" if need be
			return false;
		}
	}
	
	public boolean intersects(Rectangle rectangle) {
		float max_y = rectangle.getTop().getY();
		float max_x = rectangle.getRight().getX();
		float min_y = rectangle.getBottom().getY();
		float min_x = rectangle.getLeft().getX();
		
		//adjust for if x and y are equal to max_x and max_y if you have to
		if ( this.x <= max_x && this.x >= min_x ) {
			if (this.y <= max_y && this.y >= min_y) {
				return true;
			}else {
				return false;
			}
		}else {
			return false;
		}
		
	}

}
