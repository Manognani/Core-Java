package Except;

public class Exceptiontest1 {
	
	public void airthametic() {
		// something value/ zero
		System.out.println("Airthametic start ...... ");
		try {
		int i=100;
		int j=0;
		int k=i/j;
		System.out.println(k);
		}catch (Arithmetic0Exception e) {
			e.printStackTrace();  //  it prints the exception
		}
		
		System.out.println("Airthametic end ......");
	}
	
	
	
	
  public static void main(String[] args) {
	Exceptiontest1 c=new Exceptiontest1();
	c.airthametic();
}
}
// 0/100 get infinite, java don't know infinite, so we get exception/error after that program not execute.
// so we can handle error by using  TRY & CATCH blocks. then execute the program.
// if we get any problem in program that is exception. handle that error to execute the program that is handling.
// this is called Exception handling.