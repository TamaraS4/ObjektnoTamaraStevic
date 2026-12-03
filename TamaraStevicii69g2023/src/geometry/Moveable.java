package geometry;

public interface Moveable {

//	private boolean nekiAtribut;
	// konstante su zadovoljene
	//public final static double PI= 3.14;
	// prve dve reci su public i abstract sto ne pisemo jer se podrazumeva
	
	void moveTo(int x, int y);
	
	void moveBy(int byX, int byY);
}
