package OOPSs;

public abstract class NSE {
	// hide the un-neccesary data,show the neccesary data
	//normal methods-implementation
	public void stockinfo() {
		System.out.println("Infosys,TCS,Hindalco,Zamato,Bajaj,JIo,MRF,Nestle");
	}
	public void IPO() {
		System.out.println("Flipkart,Blinkit,Amazon");
	}
   public void holiday() {
	System.out.println("Aug15,May1,Dec25");
}
   //abstract methods-data hiding
   public abstract void brokaragecharges(); // In abstract method only declare the data

// In abstract class allows normal methods and abstract methods.Combination of declaration and implementation.Astract class ca't create object.
// In abstract class allows instance blocks,static blocks and constructor. 


{
	System.out.println("Instance block");
	}
static {
	System.out.println("static block");
	}
public NSE() {
	System.out.println("NSE constructor");
}
public static void main(String[] args) {
	NSE n=new NSE();  // can't create objective in abstract class.
}
}