package OOPSs;

public class Overloading {
	
	// same class,we have  same method name multiple methods with different parameters.
public void m1() {
	System.out.println("This is m1 method");
}
public void m1(int id) {
	System.out.println("This is m1 method::"+id);
}
public void m1(int i,String name) {
	System.out.println("m1 method..i:: "+i+ "name:: "+name);
}
public static void main(String[] args) {
	Overloading m=new Overloading();
	m.m1();
	m.m1(10);
	m.m1(20, "Hello");
}
}
