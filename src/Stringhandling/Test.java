package Stringhandling;

public class Test {
	
	public void m1(String str) {
		System.out.println("String...."+str);
		
	}
	public void m1(StringBuffer sbf) {
		System.out.println("String Buffer"+sbf);
		
	}
	public void m1(StringBuilder sbu) {
		System.out.println("String Builder"+sbu);
		
	}
	public static void main(String[] args) {
		Test t2=new Test();
		// t2.m1(null);          // Method name was same and no of parameters same different data types. if we call null value get error.
		                      // Ambiguity Error.
		
		t2.m1("Java");
		
		StringBuffer sbf=new StringBuffer("String buffer value");
		t2.m1(sbf);
		
		StringBuilder sbu=new StringBuilder("Strign  Builder value");
		t2.m1(sbu);
		
	}

}
