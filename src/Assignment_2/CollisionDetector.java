package Assignment_2;

public interface CollisionDetector {
	
	public  boolean intersects(Point point);
	
	public boolean intersects(LineSeg lineseg);
	
	public boolean intersects(Circle circle);
	
	public boolean intersects(Rectangle rectangle);
}
