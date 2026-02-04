package Assignment_2;

public class Main {

	public static void main(String[] args) {
		
		Point left = new Point(9, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,a);
		
		Point center = new Point (1,6);
		
		Circle circle = new Circle(center,0); //r = 2

		/*
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		
		System.out.println( "Rectangle intersecting Line Segment: " + rectangle.intersects(ab) );
		System.out.println( "Num of instances of rectangle: " + Rectangle.getNumOfInstances() );
		System.out.println( "Num of instances of line segment: " +  LineSeg.getNumOfInstances());
		//To maximize code reuse line segment intersecting rectangle makes all the edges of a rectangle line segments.
		System.out.println();
		
		Point center = new Point (1,6);
		
		Circle circle = new Circle(center,2); //r = 2
		
		
		System.out.println( "Circle intersecting line segment: " + circle.intersects(ab) );
		System.out.println( "Circle intersecting rectangle: " + circle.intersects(rectangle));
		System.out.println();
		
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		System.out.println( "Line Segment intersecting line segment 2 intersecting: " + ab.intersects(cd));
		
		Point center2 = new Point (4,8);
		Circle circle2 = new Circle(center2,2); //r= 2
		
		System.out.println( "Circle 2 intersecting line: " + circle2.intersects(ab) );
		System.out.println( "Circle 2 intersecting circle: " + circle2.intersects(circle) );
		System.out.println(); 
		
		Point left2 = new Point(6, 4);//6,4
		Point right2 = new Point(8, 1);
		Point top2 = new Point(8, 4);
		Point bottom2 = new Point(6, 1);//6,1
		Rectangle rectangle2 = new Rectangle(left2,right2,top2,bottom2);
		
		System.out.println( "Rectangle intersecting rectangle2: " + rectangle.intersects(rectangle2));
		System.out.println();
		
		
		System.out.println("Point intersections" );
		System.out.println("Circle: " + left.intersects(circle));		
		System.out.println("Rectangle: " + left.intersects(rectangle)); 
		System.out.println("Line segment: " + left.intersects(cd));
		System.out.println("Point: " + c.intersects(c));
		System.out.println();
		
		
		System.out.println( "Number of instances of rectangle: " + Rectangle.getNumOfInstances());
		System.out.println( "Number of instances of circle: " + Circle.getNumOfInstances());
		System.out.println( "Number of instances of lines: " + LineSeg.getNumOfInstances());
		//There are two line segments created in the main file but four others are created in line segment intersects rectangle method.
		System.out.println( "Number of instances of points: " + Point.getNumOfInstances());
	    //12 points created in the main file but four created by the point intersects rectangle and an additional four created by line segment intersecting rectangle
		
		System.out.println();
		Point o = new Point (2, 7);
		Point p = new Point (5, 7);
		LineSeg op = new LineSeg(o,p);
		System.out.println( "Line Segmenttest intersecting line segmenttest 2 intersecting: " + op.intersects(op));
	*/
}
}
