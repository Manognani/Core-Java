package OOPSs;

public class Overloading1 {
	// Method name same,No.of parameters in each method same with different data types.
	public void m1(int id) {
		System.out.println("int parameter id ::"+id);
	}
	public void m1(String name) {
		System.out.println("String parameter ::"+name);
	}
	public void m1(double amt) {
		System.out.println("double parameter ::"+amt);
		
	}
	public void m1(char grade) {
		System.out.println("Student grade ::"+grade);
	}
	public static void main(String[] args) {
		Overloading1 or1=new Overloading1();
		or1.m1(25);
		or1.m1("HI");
		or1.m1(85.2);
		or1.m1('a');
		
		
	}

}
