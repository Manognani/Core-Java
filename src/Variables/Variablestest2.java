package Variables;

public class Variablestest2 {
	int id=10; //instance variable 
	public int xyz () {
		int id=20;
		
		System.out.println(id);    //20 Java priority is local variable,execute id==20 only 
		
		System.out.println(this.id);    //10 if want execute instance variable using "this.id"
		this.id=30;
		System.out.println(this.id);  //30 Bcz this.id variable in method so execute 30 only
		System.out.println(this.id);
		System.out.println(this.id);
		return 0;
		
		
	}
	public static void main(String[] args) {
		Variablestest2 vt2=new Variablestest2 ();
		vt2.xyz();
	}

}
// instance variable and local variable names same 

// local variable names does not same 