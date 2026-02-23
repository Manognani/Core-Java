package Except;

public class Arraytest {
	public void arryindex() {                              // Array index exceptional handing
		System.out.println("Array index start....");
		try {
	  int arr[]=new int[4];
	  arr[0]=10;
	  arr[1]=20;
	  arr[2]=30;
	  arr[3]=40;
	   arr[4]=50;      // Array limit was 4 only .
		}catch(ArrayIndexOutOfBoundsException e) {
			e.printStackTrace();
		}
		System.out.println("Array index end .....");
	}
		public void nullpointer() {                             // Null pointer exceptional handling
			System.out.println("Null pinter start ....");
		
	     try {
			Integer i=null;  // null can' addition get exception.
			int j=10;
			int k=i+j;
			System.out.println(k);
	     }catch(NullPointerException e) {
	    	 e.printStackTrace();
	     }
			
	     System.out.println("Null pointer end ....");
	
	  
	}
		public void numberformat() {                       //   Number format exception handling
			System.out.println("Number formate start ...");
			try {
			String s="123abc";                // 123,123,124 string value convert to number but 123bn,12cvb,cv25 don't convert integer.
			Integer val=Integer.valueOf(s); // converting string value into integer value
			}catch(NumberFormatException e) {
				e.printStackTrace();
			}
			System.out.println("Number formate end ....");
		}

		public void interrupted() {
			System.out.println("interrupted start ...");
			for(int i=0;i<5;i++) {              // Compile exceptional handling.
				System.out.println(i);
				try {
					Thread.sleep(5000);       // execute program 5sec late
				}catch(InterruptedException e ) {
					e.printStackTrace();
				}
				System.out.println("interrupted end ...");
			}
				
			
		
			
			public void interrupted1() throws InterruptedException {
				
				for(int i=0;i<5;i++) {
					System.out.println(i);
					
					Thread.sleep(5000);
				}
			
			
			
				
		}
		
		
	
	public static void main(String[] args) throws InterruptedException {
		Arraytest a=new Arraytest();
		a.arryindex();
		a.nullpointer();
		a.numberformat();
		a.interrupted();
		a.interrupted1();
	}

}
// two types of exceptional handling 1.run time exceptional handing 2. compile exceptional handing.

// throws declaration  pass the exception to the calling method




