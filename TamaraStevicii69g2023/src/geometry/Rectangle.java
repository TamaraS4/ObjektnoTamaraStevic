package geometry;

import java.awt.Graphics;

public class Rectangle extends Shape {

	private Point upperLeft;
	private int width;
	private int height;
	
	
	public Rectangle () {
		
	}
	
//	public Rectangle (Point upperLeft, int width, int height) {
//		this(upperLeft, width, height);
//		
//	}
	
	public Rectangle (Point upperLeft, int width, int height,boolean selected) {
		this.upperLeft= upperLeft;
		this.width=width;
		this.height=height;
		this.selected=selected;
		
	}
		
	
	public Point getUpperLeft () {
		return upperLeft;
	}
	public int getWidth() {
		return width;
	}
	public int getHeight() {
		return height;
	}
	
	public void setUpperLeft(Point upperLeft) {
		this.upperLeft=upperLeft;
	}
	public void setWidth(int width) {
		this.width= width;
	}
	
	
	@Override
	public void draw (Graphics g) {
		g.drawRect(upperLeft.getX(), upperLeft.getY(), width, height);
	}
	
	public int area(int width,int height) {
		int P;
		P= width * height;
		return P;
	}
	public int circumference (int widh, int height) {
		int o;
		o= 2* width +2* height;
		return o;
	}
}
