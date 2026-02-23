package Collect;

public class Typecasting {
	private static final String Charector = null;

	public static void main(String[] args) {
		int i=10;
		long l=i;  //implicit type casting.  int vaue store in long value large data store int small type
		
		long l2=500;
		int i2=(int) l2;// explicit type casting unable to store long in int bcz long big size compared to int.to conver long into int.
		
		Object obj="teja It";
		String s=(String) obj;  // explicit type casting  .large type data store in small type data
		
		Object ob1= 21.30;
		double d=(double)ob1;
		
		Object ob2=50.90f;
		float f=(float)ob2;
		
		Object ob3='a';
		char c=(char)ob3;
		
		Object ob4=true;
		Boolean b=(boolean)ob4;
		
		Object ob5=false;
		boolean b1=(boolean)ob5;
		
		
// one data type value store in anthoer data type it is implicit type cate.one data type value unable to store another data type. it is explicit type casting.
		
		
	}

}
