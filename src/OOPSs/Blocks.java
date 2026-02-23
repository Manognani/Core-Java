package OOPSs;

public class Blocks {
	
	public Blocks() {                               // with out return type it should be a constructor, no need to call separately.constructor inside objective.
		System.out.println("Constrcutor"); 
	}
	
	{
		System.out.println("Instance block");       // {} Empty brackets instance block.   
	}
	
	public void m1() {
		System.out.println("Instance method");
	}
	
	static {
		System.out.println("static block");
	}
	
public static void main(String[] args) {
	 Blocks b=new Blocks(); // with objective instance block,constructor,methods & variables executed, with objective static block executed.
	 b.m1(); //use this to call methods
}
}
