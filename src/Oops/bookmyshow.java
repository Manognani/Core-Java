package Oops;

public class bookmyshow {
	
	public void ticketbooking(String catg) {
		if(catg.equals("platinum")) {
			System.out.println("your seat allocated in platinum category");
		}else if(catg.equals("gold")) {
			System.out.println("your seat allocated in gold category");
		}else if(catg.equals("silver")) {
			System.out.println("your seat allocated in silver category");
		}else {
			System.out.println("your seat allocated in nela ticket");
		}
	}

	public static void main(String[] args) {
		bookmyshow t=new bookmyshow();
		t.ticketbooking("silver");
	}
}

// in if condition for integers using < > =. and in if condition using for characters/strings using ".equal".
// without if, else if condition does not work and else condition also. without else or else if, if condition executes.