package Variables;

public class Variablestest {
	public int abc () {
		int a=10;// if Assign multiple value to same variable in java it shows last Assigned value only
		System.out.println(a); 
		a=12;
		a=11;
		System.out.println(a);
		a=20;
		a=90;
		System.out.println(a);
		return 0;
	}
	public static void main(String[] args) {
		Variablestest vt=new Variablestest();
		vt.abc();
	}

}
