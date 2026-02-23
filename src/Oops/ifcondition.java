package Oops;

public class ifcondition {
	
	public void result(int marks) {
		if(marks>34) {
			System.out.println("student fail");
		}else {
			System.out.println("student pass");
		}
	}
	public static void main(String[] args) {
		ifcondition s=new ifcondition();
		s.result(35);
		
	}

}
