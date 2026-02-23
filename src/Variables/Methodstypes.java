package Variables;

public class Methodstypes {
	
	
	public int m1 () { // Instance method 
		return 123;
	}
	public static int m2() { // Static method
		return 1234;
	}
	public static void main(String[] args) {
		Methodstypes mt=new Methodstypes();
		System.out.println(mt.m1());
		System.out.println(Methodstypes.m2());
	}

}
