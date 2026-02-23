package Variables;

public class Hyderabadcentral {
	
	int total=0;     // instance variable
	public int mobiles() {
		int realme=12000;  // local variable 
		int Iphone=14000;
	 total=realme+Iphone;
		return total;

}
	public int appliances() {
		int fridge=15000;
		int AC= 20000;
	 total=fridge+AC;
		return total;
		
	}
	
	public int electronics() {
		int laptop=25000;
		int tv=30000;
	 total=laptop+tv;
		return total;
	}
	
public static void main(String[] args) {
	Hyderabadcentral hc=new Hyderabadcentral();
	System.out.println("mobile bill::"+hc.mobiles());
	System.out.println("appliances bill::"+hc.appliances());
	System.out.println("electronics bill::"+hc.electronics());
   int TotalBill=hc.mobiles()+hc.appliances()+hc.electronics();
   System.out.println("Total Bill::"+TotalBill);
    }

}



// "total" using in instance variables part and local variables part in main method. its occupied less space in stack storage same variable name reused.
// different variable names are used to Application performance was decreased.it will take more time work the application. 
