package OOPSs;

public class VariableParent {
	int id=50;
	public void test1() {
		int id =20;
		 id =30;
		System.out.println(id);
		System.out.println(this.id);
		
	}
	public static void main(String[] args) {
		VariableParent vc=new VariableParent();
		vc.test1();

}
}
