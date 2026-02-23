package OOPSs;

public final class Finaltestchild extends Finaltestparent {// final class can't extend
	final int id=15; 
	@Override
	public void m1() {
		System.out.println("Parent method m1 ::"); // this method in both the classes so it is overridden
	}
	@Override
	public void m2() {
		 id =15; //use this final keyword to not override the variables.
		System.out.println(id);
	}
	public static void main(String[] args) {
		Finaltestchild fc=new Finaltestchild();
		fc.m2();
		fc.m1();
	}

}
// using interface achive multi inheritance