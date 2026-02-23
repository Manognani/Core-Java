package OOPSs;

public class Abhibus implements Phonepe {
	
	public void ticketbooking() {
		String from="Guntur";
		String to="Hyderabad";
		String name="Sai";
		int ticketprice=1000;
		System.out.println("from ::"+from);
		System.out.println("to ::"+to);
		System.out.println("name ::"+name);
		System.out.println("ticketprice ::"+ticketprice);
		
				
	}
	public static void main(String[] args) {
		Abhibus ab=new Abhibus();
		ab.ticketbooking();
	}

}





















// In Normal method access Abstract method through inheritance through "implements" keyword