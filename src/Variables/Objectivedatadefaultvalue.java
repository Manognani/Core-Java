package Variables;

public class Objectivedatadefaultvalue {
	
	// Objective data types are classes because of that default value is "NULL" Customized data type /class or default data types/class does not matter,
	Byte a;                                      // default value is NULL only.
	Short s;
	Long l;
	Integer i;
	Double d;
	Float f;
	Character c;
	Boolean bb;
	String str;
	Lulumall p; // customized class 
	
	public static void main(String[] args) {
		Objectivedatadefaultvalue dt=new Objectivedatadefaultvalue();
		System.out.println(dt.a);
		System.out.println(dt.s);
		System.out.println(dt.l);
		System.out.println(dt.i);
		
		System.out.println(dt.d);
		System.out.println(dt.f);
		
		System.out.println(dt.c);
		System.out.println(dt.bb);
		
		System.out.println(dt.str);
		
		System.out.println(dt.p);
	}

}
