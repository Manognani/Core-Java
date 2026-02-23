package Feautures8;

public interface HR {
	
	public String company();
	
	public default String role() {
		return"Human Resource";
	}
	
	public default void attendence() {
		System.out.println("HR team attendance must be 75%");
	}
public static void location() {
	System.out.println("Hyderabad");
}
}
