package geometry;

import java.awt.Graphics;

public class Line extends Shape {

	private Point startPoint;
	private Point endPoint;
	
	
	public Line () {
	
	}
	
	public Line(Point startPoint, Point endPoint) {
		this.startPoint= startPoint;
		this.endPoint= endPoint;
	}
	public Line(Point startPoint, Point endPoint, boolean selected) {
		this(startPoint, endPoint);
		this.selected=selected; 
	}
	
	@Override
	public int compareTo(Shape o) {
		if(o instanceof Line) {
			Line temp= (Line)o;
			return (int) (this.lenght() - temp.lenght());
		}
		return 0;
	}
	
	
	
	@Override
	public void draw (Graphics g) {
		g.drawLine(startPoint.getX(), startPoint.getY(), endPoint.getX(), endPoint.getY());
	}
	
	@Override
	public void moveTo(int x, int y) {
		// Nema implementaciju
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		startPoint.moveBy(byX, byY);
		endPoint.moveBy(byX, byY);
		
	}
	
	public double lenght() {
		return startPoint.distance(endPoint);
	}
	
	public Point getStartPoint () {
	return startPoint;
	}
	public Point getEndPoint () {
		return endPoint;
	}
	
	public void setStartPoint(Point startPoint) {
		this.startPoint= startPoint;
	}
	public void setEndPoint(Point endPoint) {
		this.endPoint= endPoint;
	}

	

	
	
	
}

