package Assignment_2;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class A2Test {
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
		Circle circle = new Circle(center,2);
		
		System.out.println( "Circle intersecting line segment: " + circle.intersects(ab) );
		System.out.println( "Circle intersecting rectangle: " + circle.intersects(rectangle));
		System.out.println();
		
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		System.out.println( "Line Segment intersecting line segment 2 intersecting: " + ab.intersects(cd));
		
		Point center2 = new Point (4,8);
		Circle circle2 = new Circle(center2,2);
		
		System.out.println( "Circle 2 intersecting line: " + circle2.intersects(ab) );
		System.out.println( "Circle 2 intersecting circle: " + circle2.intersects(circle) );
		System.out.println(); 
		
		Point left2 = new Point(6, 4);
		Point right2 = new Point(8, 1);
		Point top2 = new Point(8, 4);
		Point bottom2 = new Point(6, 1);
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
	*/
	

	@Test
	void RectangleIntersectingLineTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		boolean result = rectangle.intersects(ab);
		
		assertEquals(true,result); 
	}
	
	@Test
	void RectangleIntersectingLineFalse() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 6);
		Point b = new Point (1, 2);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		boolean result = rectangle.intersects(ab);
		
		assertEquals(false,result); 
	}
	
	@Test
	void RectangleIntersectingLineTangent() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 6);
		Point b = new Point (2, 2);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		boolean result = rectangle.intersects(ab);
		
		assertEquals(true,result); 
	}
	
	@Test
	void RectangleIntersectingCircleTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		boolean result = rectangle.intersects(circle);
		
		
		
		assertEquals(true, result);
	}
	
	@Test
	void RectangleIntersectingCircleFalse() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,1);
		
		boolean result = rectangle.intersects(circle);
		
		
		
		assertEquals(false, result);
	}
	
	@Test
	void RectangleIntersectingCircleTangent() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = rectangle.intersects(circle);
		
		
		
		assertEquals(true, result);
	}
	
	@Test
	void RectangleIntersectingPointTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		boolean result = rectangle.intersects(left);
		
		assertEquals(true,result);
	}
	
	@Test
	void RectangleIntersectingPointFalse() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point(3, 6);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		boolean result = rectangle.intersects(a);
		
		assertEquals(false,result);
	}
	
	@Test
	void RectangleIntersectingRectangleTangency() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point left2 = new Point(6, 4);
		Point right2 = new Point(8, 1);
		Point top2 = new Point(8, 4);
		Point bottom2 = new Point(6, 1);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		Rectangle rectangle2 = new Rectangle(left2,right2,top2,bottom2);
		
		boolean result = rectangle.intersects(rectangle2);
		assertEquals(true,result);
	}
	
	@Test
	void RectangleIntersectingRectangleTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point left2 = new Point(3, 4);
		Point right2 = new Point(8, 1);
		Point top2 = new Point(8, 4);
		Point bottom2 = new Point(3, 1);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		Rectangle rectangle2 = new Rectangle(left2,right2,top2,bottom2);
		
		boolean result = rectangle.intersects(rectangle2);
		assertEquals(true,result);
	}
	
	@Test
	void RectangleIntersectingRectangleFalse() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point left2 = new Point(3, 2);
		Point right2 = new Point(8,1);
		Point top2 = new Point(8, 2);
		Point bottom2 = new Point(3, 1);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		Rectangle rectangle2 = new Rectangle(left2,right2,top2,bottom2);
		
		boolean result = rectangle.intersects(rectangle2);
		assertEquals(false,result);
	}
	
	@Test
	void LineIntersectingRectangleTestTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		boolean result = ab.intersects(rectangle);
		
		assertEquals(true,result);
	}
	
	@Test
	void LineIntersectingRectangleTestFalse() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 6);
		Point b = new Point (1, 2);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		boolean result = ab.intersects(rectangle);
		
		assertEquals(false,result);
	}
	
	@Test
	void LineIntersectingRectangleTestTangent() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (2, 6);
		Point b = new Point (2, 2);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		LineSeg ab = new LineSeg(a,b);
		
		boolean result = ab.intersects(rectangle);
		
		assertEquals(true,result);
	}
	
	@Test
	void LineintersectingCircleTrue() {
		
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		LineSeg ab = new LineSeg(a,b);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = ab.intersects(circle);
		assertEquals(true,result);
	}
	
	@Test
	void LineintersectingCircleFalse() {
		
		Point a = new Point (2, 2);
		Point b = new Point (2, 8);
		LineSeg ab = new LineSeg(a,b);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = ab.intersects(circle);
		assertEquals(false,result);
	}
	
	@Test
	void LineintersectingCircleTangent() {
		
		Point a = new Point (2, 7);
		Point b = new Point (5, 7);
		LineSeg ab = new LineSeg(a,b);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = ab.intersects(circle);
		assertEquals(true,result);
	}
	
	@Test
	void LineIntersectinglineFalse() {
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		LineSeg ab = new LineSeg(a,b);
		
		Point c = new Point (6, 6);
		Point d = new Point (5, 2);
		LineSeg cd = new LineSeg(c,d);
		
		boolean result = ab.intersects(cd);
		assertEquals(false,result);
	}
	
	@Test
	void LineIntersectinglineTrue() {
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		LineSeg ab = new LineSeg(a,b);
		
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		
		boolean result = ab.intersects(cd);
		assertEquals(true,result);
		
	}

	
	@Test
	void LineIntersectingPointTrue() {
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		
		Point left = new Point(6, 6);
		
		boolean result = cd.intersects(left);
		assertEquals(true,result);
	}
	
	@Test
	void LineIntersectingPointFalse() {
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		
		Point left = new Point(2, 5);
		
		boolean result = cd.intersects(left);
		assertEquals(false,result);
	}
	
	@Test
	void CircleIntersectingLineFalse() {
		Point a = new Point (2, 2);
		Point b = new Point (2, 8);
		LineSeg ab = new LineSeg(a,b);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = circle.intersects(ab);
		assertEquals(false,result);
		
	}
	
	@Test
	void CircleIntersectingLineTrue() {
		Point a = new Point (2, 2);
		Point b = new Point (4, 8);
		LineSeg ab = new LineSeg(a,b);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = circle.intersects(ab);
		assertEquals(true,result);
		
	}
	
	@Test
	void CircleIntersectingLineTangent() {
		Point a = new Point (2, 7);
		Point b = new Point (5, 7);
		LineSeg ab = new LineSeg(a,b);
		
		Point center = new Point (4,6);
		Circle circle = new Circle(center,1);
		
		boolean result = circle.intersects(ab);
		assertEquals(true,result);
		
	}
	
	@Test
	void CircleIntersectingPointTangent() {
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point left = new Point(1, 8);
		boolean result = circle.intersects(left);
		assertEquals(true,result);
	}
	
	@Test
	void CircleIntersectingPointFalse() {
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point left = new Point(1, 9);
		boolean result = circle.intersects(left);
		assertEquals(false,result);
	}
	
	@Test
	void CircleIntersectingPointTrue() {
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point left = new Point(2, 5);
		boolean result = circle.intersects(left);
		assertEquals(true,result);
	}
	
	@Test
	void CircleIntersectingCircleTrue() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point center2 = new Point (4,8);
		Circle circle2 = new Circle(center2,2);
		
		boolean result = circle.intersects(circle2);
		assertEquals(true,result);
	}
	
	@Test
	void CircleIntersectingCircleFalse() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point center2 = new Point (4,8);
		Circle circle2 = new Circle(center2,1);
		
		boolean result = circle.intersects(circle2);
		assertEquals(false,result);
	}
	
	@Test
	void CircleIntersectingCircleTrue2() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point center2 = new Point (1,6);
		Circle circle2 = new Circle(center2,1);
		
		boolean result = circle.intersects(circle2);
		assertEquals(true,result);
		
	}
	
	@Test
	void CircleIntersectingCircleTangent() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point center2 = new Point (4,6);
		Circle circle2 = new Circle(center2,1);
		
		boolean result = circle.intersects(circle2);
		assertEquals(true,result);
	}
	
	@Test
	void CircleIntersectingRectangleTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		boolean result = circle.intersects(rectangle);
		assertEquals(true, result);
	}
	
	@Test
	void CircleIntersectingRectangleFalse() {
		Point left = new Point(3, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(3, 3);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		boolean result = circle.intersects(rectangle);
		assertEquals(false, result);
	}
	
	@Test
	void CircleIntersectingRectangleTangent() {
		Point left = new Point(3, 8);
		Point right = new Point(6, 3);
		Point top = new Point(6, 8);
		Point bottom = new Point(3, 3);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		boolean result = circle.intersects(rectangle);
		assertEquals(true, result);
	}
	
	@Test
	void PointIntersectingPointTrue() { 
		Point c = new Point (6, 6);
		
		boolean result = c.intersects(c);
		assertEquals(true,result);
	}
	
	@Test
	void PointIntersectingPointFalse() { 
		Point c = new Point (6, 6);
		Point d = new Point (6, 5);
		
		boolean result = c.intersects(d);
		assertEquals(false,result);
	}
	
	
	
	@Test
	void PointIntersectingCircleTangent() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point left = new Point(1, 8);
		boolean result = left.intersects(circle);
		assertEquals(true,result);
	}
	
	@Test
	void PointIntersectingCircleTrue() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point left = new Point(2, 5);
		boolean result = left.intersects(circle);
		assertEquals(true,result);
	}
	
	@Test
	void PointIntersectingCircleFalse() {
		Point center = new Point (1,6);
		Circle circle = new Circle(center,2);
		
		Point left = new Point(1, 9);
		boolean result = left.intersects(circle);
		assertEquals(false,result);
	}
	
	@Test
	void PointIntersectingRectangleTrue() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		boolean result = left.intersects(rectangle);
		
		assertEquals(true,result);
	}
	
	@Test
	void PointIntersectingRectangleTangent() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (4, 4);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		boolean result = a.intersects(rectangle);
		
		assertEquals(true,result);
	}
	
	@Test
	void PointIntersectingRectangleFalse() {
		Point left = new Point(2, 5);
		Point right = new Point(6, 3);
		Point top = new Point(6, 5);
		Point bottom = new Point(2, 3);
		
		Point a = new Point (3, 6);
		Rectangle rectangle = new Rectangle(left,right,top,bottom);
		
		boolean result = a.intersects(rectangle);
		
		assertEquals(false,result);
	}
	
	@Test
	void PointIntersectingLineTrue() {
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		
		Point left = new Point(6, 6);
		
		boolean result = left.intersects(cd);
		assertEquals(true,result);
	}
	
	@Test
	void PointIntersectingLineFalse() {
		Point c = new Point (6, 6);
		Point d = new Point (1, 2);
		LineSeg cd = new LineSeg(c,d);
		
		Point left = new Point(2, 5);
		
		boolean result = left.intersects(cd);
		assertEquals(false,result);
	}

}

