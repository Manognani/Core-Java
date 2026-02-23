package Except;

public class stackoverflowerror {
	public void m1() {
		System.out.println("m1 method");
		m2();
	}
	public void m2() {
		System.out.println("m2 method");
		m3();
	}
	public void m3() {
		System.out.println("m3 method");
		m4();
	}
	public void m4() {
		System.out.println("m4 method");
		m1();
	}
public static void main(String[] args) {
	stackoverflowerror s=new stackoverflowerror();
	s.m1();
}
}
// m1 method call from main method, m2 call from the m1, m3 call from the m2, m4 call from the m3 and again m1 call from m4.
// Iterations happen continously then get error bcz memory outage. this error called stackoverflowerror.