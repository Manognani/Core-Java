package Functionaljava8;
@FunctionalInterface
public interface TejaIT {  // functional interface have one abstract method and multiple static and default methods.
		
	public abstract String tagline(String val);

public static void main(String[] args) {   // interface implementation in child class. insted of giving in child calss give in this interface only
	                                        // this is anpnumus inner type. 
	TejaIT t=new TejaIT() {                    // TejaIT t=new TejaIT(){
		                                       //                        }  this is anonmus inner type.insde tagline method override return value.   
	@Override
	public String tagline(String val) {         
	   return "Teja IT".concat(val);
		}
	};
	String tagline=t.tagline(" Your Java Stop!");
	System.out.println(tagline);
	
	
System.out.println("++++++++++++++++++++");



 TejaIT t1= val->"Teja IT".concat(val);

        

String tagline1=t1.tagline(" Your Java Stop!");
    System.out.println(tagline1);

}
}
// lamda function write in beetween method () and method body {} ->.
// then remove (),{}
// then remove object and constructor, method and 