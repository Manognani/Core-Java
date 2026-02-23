package Variables;

public class Datatypesdefaultvalues {
	// these are number data types, default value is zero. if not assign any value java assigned one value that is default value .
	// without assign any value to any variable it should be declaration.
	byte b;
	short s;
	long l;
	int i;
	// Decimal data type default value 0.0
	float f;
	double d;
	//....................
	
	char c; //  default value empty space
	boolean bb; // default value  false
	
	public static void main(String[] args) {
		Datatypesdefaultvalues dt=new Datatypesdefaultvalues();
		System.out.println(dt.b);
		System.out.println(dt.s);
		System.out.println(dt.i);
		System.out.println(dt.f);
		System.out.println(dt.d);
		
		System.out.println(dt.c);
		System.out.println(dt.bb);
	}
	

}
