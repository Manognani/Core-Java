package OOPSs;

public class Variablechild extends VariableParent {
	int id=10;
	public void test() {
		int id =20;
		 id =30;
		System.out.println(id);
		System.out.println(this.id);
		System.out.println(super.id);
		
	}
	public static void main(String[] args) {
		Variablechild vc=new Variablechild();
		vc.test();
		
	}

}
