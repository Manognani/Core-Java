package Except;

public class Finallytest {
	public void m1() {
		try {
		int i=100;
		int j=0;        // arithmetic exception.
		int k=i/j;
		System.out.println(k);
		System.out.println("Try block");
		}catch (ArithmeticException e) {
			System.out.println("Catch block");
			e.printStackTrace();
		}finally {
			// connection, session, files
			System.out.println("final block");
		}
	}
	public static void main(String[] args) {
		Finallytest f=new Finallytest();
		f.m1();
	}

}
// either exception getting or not final block execute.