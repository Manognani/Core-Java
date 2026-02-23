package practice;

public class methods {
	public int m1() {
		int a=10;
		int b=20;
		int c=a+b;
		return c;
	}
	public static int m2() {
		int A=10;
		int B=20;
		int C=A+B;
		return C;
	}
	public static void main(String[] args) {
		methods m=new methods();
	   int M=m.m1();
	   int MM=methods.m2();
		System.out.println(M);
		System.out.println(MM);
	}

}
