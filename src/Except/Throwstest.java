package Except;

public class Throwstest { //compile exception handling. 
	public void m1() throws InterruptedException {
		for(int i=0;i<10;i++) {
			System.out.println(i);
			
			Thread.sleep(3000);
		}
			
		}
		public void m2() throws InterruptedException {
			m1();
		}
		public void m3() throws InterruptedException {
			m2();
		}
		public void m4() throws InterruptedException {
			m3();
		}
		
	
	
public static void main(String[] args) throws InterruptedException {
	Throwstest t=new Throwstest();
	t.m1();
}
}
//throws declaration will pass the exception to the caller method.

// inside m2 method we have to call m1 method, if m1 method have throws declaration, m2 method also must have throws declaration.
// using throws to skipping the exception handle. try and catch blocks only handle the exceptions.