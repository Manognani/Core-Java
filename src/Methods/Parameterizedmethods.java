package Methods;

public class Parameterizedmethods {
	
	public void m1() {
		System.out.println("zero parameter");
	}
	public void m2(int id) {
		System.out.println("one parameter.. int value:: "+id);
	}
	public void m3(String name ) {
		System.out.println("one parameter.. string value:: "+name);
	}
	public void m4(double value ) {
		System.out.println("one parameter.. double value:: "+value);
	}
	public void m5(int i, float f, String s,char c ) {
		System.out.println("four parameters.."+i+", "+f+" ,"+s+", "+c);
	}
	public static void main(String[] args) {
		Parameterizedmethods m=new Parameterizedmethods();
		m.m1();
		m.m2(10);
		m.m3("Hi");
		m.m4(10.0);
		m.m5(10, 12.5f, "Hello", 'a');
	}

}
// Byte and short not recommended, instead of using int. if you can use we will get error.
