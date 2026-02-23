package Feautures8;

public interface Teamlead {
 
	public String company();
	
	public default String role() {       // default methods to overcome daimond problem.
		return "Technical Teamlead";
		
	}
	
	public static void location() {
		System.out.println("Banglore");
	}
}
