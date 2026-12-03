package geometry;

import java.awt.Graphics;

public class Point  extends Shape{

	private int x; 
	private int y;
	
	@Override
	public void moveTo(int x, int y) {
		this.x=x;
		this.y=y;
		
	}

	@Override
	public void moveBy(int byX, int byY) {
		x += byX;
		y+=byY;
		// moveTo (100,100)
		// posle izvrsavanja x=100 , y=100
		// moveBy posle izvrsavanja
		// x=150, y=150
		
	}
	
	public Point () {
		
	}
	
	public Point(int x , int y ) {
		this.x= x;
		this.y= y;
	}
	public Point(int x, int y, boolean selected) {
		this(x, y);
		this.selected=selected;
	}
	
	@Override
	public void draw(Graphics g) {
		g.drawLine(x + 3, y, x - 3, y);
		g.drawLine(x, y+3, x, y-3);
		
	}
	
	public double distance(Point p) {
		double dx= x- p.getX();
		double dy= y- p.getY();
		return Math.sqrt(dx*dx + dy*dy);
		
	}
	@Override
	public int compareTo(Shape o) {
		if (o instanceof Point) {
		Point temp= (Point)o;
		Point coordinateStart = new Point (0,0);
		return (int) (this.distance(coordinateStart)- temp.distance(coordinateStart));
	}
		return 0;
	}
	
	
	
	public int getX () {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	
	
	public void setX(int x) {
	this.x = x; 
	}
	
	public void setY(int y) {
		this.y= y;
	}

	
	

	
	
	
}

	