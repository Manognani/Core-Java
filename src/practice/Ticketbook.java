package practice;

public class Ticketbook implements interface1  {
	public void ticketbooking() {
		String from="guntur";
		String to="Hyderabad";
		String name="Manogna";
		int age= 30;
		char Seat='A';
		int Price=1000;
		System.out.println("from ::"+from);
		System.out.println("to ::"+to);
		System.out.println("name ::"+name);
		System.out.println("age ::"+age);
		System.out.println("price ::"+Price);
		System.out.println("seat ::"+Seat);
				
	}
	public static void main(String[] args) {
		Ticketbook tb=new Ticketbook();
		tb.ticketbooking();
	}

}
