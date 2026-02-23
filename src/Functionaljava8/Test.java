package Functionaljava8;

public class Test {
// Public- Access modifier
//	String-Return type
// data-Method name
//{} -method body
// return- return statment
// "Teja IT"-return value.	
	
public String data(String input) {
		return "Teja IT"+input;
	}



	public static void main(String[] args) {
		Test t=new Test();
		System.out.println(t.data(" Your Jva Stop!"));
	}

}
