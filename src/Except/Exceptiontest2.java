package Except;

public class Exceptiontest2 {
	public static void main(String[] args) {
		try {
		int i=10;
		int j=0;
		int k=i/j;
		System.out.println(k);
		}catch (ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}catch (Throwable e) {     
		      e.printStackTrace();
		}catch(RuntimeException e) {
			e.printStackTrace();
		}catch (ArithmeticException e) {
		     e.printStackTrace();
		}catch(Exception e) {
		   e.printStackTrace();
		}catch (Throwable e) {
			e.printStackTrace();
		}

}
}
// this catch block access through arithmetic exception parent blocks.one try block have multiple catch blocks
// this catch block handle the exception any of them so that we create multiple catch blocks.insted of arithmetic we can use 
// parent classes like runtime, exception,throwable like this.
// 1st we need to write child class exceptions only.1st write parent then child exceptions we get error.
// arithmetic-runtimeexception-exception-throwble- ======== Arithmetic parent classes.